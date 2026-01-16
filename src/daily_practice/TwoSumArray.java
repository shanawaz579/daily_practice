package daily_practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TwoSumArray {
//	
//	Given an array of integers nums and an integer target, return the indices of two numbers that add up to target.
//			Input: nums = [2, 7, 11, 15], target = 9
//			Output: [0, 1]
//			Explanation: nums[0] + nums[1] = 2 + 7 = 9

	// This solution works only if array is sorted .
	public static void sumArray(int arr[], int sum) {

		int stIndex = 0;
		int endIndex = arr.length - 1;

		while (stIndex < endIndex) {

			int arraySum = arr[stIndex] + arr[endIndex];

			if (arraySum == sum) {
				System.out.print(stIndex + " " + endIndex);
				break;
			} else if (arraySum > sum) {

				endIndex--;
			} else {

				stIndex++;
			}

		}
	}

	public static void unSortedArraySum(int arr[], int sum) {

		Map<Integer, Integer> visited = new HashMap<Integer, Integer>();

		for (int i = 0; i < arr.length; i++) {

			int sumToCheck = sum - arr[i];

			if (visited.containsKey(sumToCheck)) {

				System.out.print(visited.containsKey(sumToCheck) + "  " + i);

			} else {
				visited.put(arr[i], i);
			}
		}

	}

//    Your Task for Tomorrow
//
//	**Problem: Contains Duplicate**
//
//	Given an integer array `nums`, return `true` if any value appears at least twice.
//	```
//	Input: nums = [1, 2, 3, 1]
//	Output: true

	public static boolean checkDuplicate(int[] arr) {

		List<Integer> visited = new ArrayList<>();

		for (int i = 0; i < arr.length; i++) {

			if (visited.contains(arr[i])) {
				return true;
			} else {
				visited.add(arr[i]);
			}
		}

		return false;
	}

//	
//	Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`.
//			```
//			Input: s = "anagram", t = "nagaram"
//			Output: true
//
//			Input: s = "rat", t = "car"
//			Output: false

	public static boolean isAnagram() {

		String s = "anagram", t = "nagaram";

		if (s.length() != t.length()) {
			return false;
		}

//		(s.length(), t.length());

		Map<Character, Integer> count = new HashMap<Character, Integer>();

		for (int i = 0; i < s.length(); i++) {

			char sChar = s.charAt(i);
			char tchar = t.charAt(i);

			if (!count.containsKey(sChar)) {
				count.put(sChar, 1);
			} else {
				count.put(sChar, count.get(sChar) + 1);
			}

			if (!count.containsKey(tchar)) {
				count.put(tchar, -1);

			} else {
				count.put(tchar, count.get(tchar) - 1);
			}
		}

		for (int countVal : count.values()) {
			if (countVal != 0) {
				return false;
			}
		}

		return true;

	}

//	Problem: Group Anagrams
//
//	This one combines everything you've learned.
//	```
//	Input: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
//	Output: [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]

	public static Map<String, List<String>> groupingAnargam(String[] strs) {

//		String[] strs = { "eat", "tea", "tan", "ate", "nat", "bat" };
//		Output: [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]

		Map<String, List<String>> anaGroup = new HashMap<String, List<String>>();

		for (String ana : strs) {

			char[] cArray = ana.toCharArray();

			Arrays.sort(cArray);
			String key = new String(cArray);

			if (!anaGroup.containsKey(key)) {

				List<String> ls = new ArrayList<String>();
				anaGroup.put(key, ls);
			}

			List<String> ls = anaGroup.get(key);
			ls.add(ana);
			anaGroup.put(key, ls);
		}

		return anaGroup;

	}

//	
//	Top K Frequent Elements
//	```
//	Input: nums = [1,1,1,2,2,3], k = 2
//	Output: [1, 2]
//
//	Explanation: 1 appears 3 times, 2 appears 2 times.
//	Return the 2 most frequent elements.

	public static int[] TopKFrequentElements(int[] nums, int k) {

		Map<Integer, Integer> numCountMap = new HashMap<Integer, Integer>();
		for (int num : nums) {
			if (!numCountMap.containsKey(num)) {
				numCountMap.put(num, 1);
			} else {
				int val = numCountMap.get(num);
				numCountMap.put(num, val + 1);
			}
		}

		// sort values

		List<Integer> valueList = (List<Integer>) numCountMap.values();
		Collections.sort(valueList);

		// find top k
		int[] result = new int[k];

		for (int i = 0; i < k; i++) {

			Integer topVal = valueList.get(i);
			for (Entry<Integer, Integer> row : numCountMap.entrySet()) {
				if (row.getValue().equals(topVal)) {
					result[i] = row.getKey();
				}

			}

		}

		return result;

	}

//	
//	Input: "A man, a plan, a canal: Panama"
//		Output: true (ignoring spaces and punctuation)

	public static boolean isPalindrom(String str) {

		str = str.toLowerCase();

		int i = 0, j = str.length();

		boolean isPalind = true;

		while (i <= j) {

			while (true) {

				if (!(str.charAt(i) <= 'z' && str.charAt(i) >= 'a')) {
					i++;
				} else {
					break;
				}

			}

			while (true) {

				if (!(str.charAt(j) <= 'z' && str.charAt(j) >= 'a')) {
					j--;
				} else {
					break;
				}

			}

			if (!(str.charAt(j) == str.charAt(i))) {

				isPalind = false;
				break;
			}

		}

		return isPalind;

	}

	public int calculateContainer(int[] heights) {

//		int[] heights = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

		int left = 0, right = heights.length - 1;
		int maxArea = 0;

		while (left < right) {

			int width = right - left;
			if (heights[left] <= heights[right]) {
				maxArea = Math.max(maxArea, width * heights[left]);
				left++;
			} else {
				maxArea = Math.max(maxArea, width * heights[right]);
				right++;
			}

		}

		return maxArea;

	}

	// Problem: Maximum Subarray Sum of Size K*

	public static int maximumSubArray(int arr[], int k) {

		int i = 0;
		int windowSum = 0;
		int sum = 0;
		while (i < arr.length) {
			if (i < k) {
				windowSum = windowSum + arr[i];
			} else {
				windowSum = windowSum - arr[i - k] + arr[i];
				sum = Math.max(windowSum, sum);
			}

			i++;
		}

		return sum;
	}



	public static void variantWindowSize(String str) {

		String maxStr = "";
		Set<Character> visited = new HashSet<Character>();
		int startIndex = 0, endIndex = 1;

		while (endIndex < str.length()) {

			while (startIndex < endIndex) {
				if (visited.contains(str.charAt(endIndex))) {
					startIndex++;
				}
			}
			String windowStr = str.substring(startIndex, endIndex);
			if (windowStr.length() > maxStr.length()) {
				maxStr = windowStr;
			}
			if (!visited.contains(str.charAt(endIndex))) {
				visited.add(str.charAt(endIndex));
			}
			endIndex++;
		}
	}

//	New pattern. Crucial for interviews.
//
//	**Problem: Search in Rotated Sorted Array**
//	```
//	Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 0
//	Output: 4 (index of target)
//	Rotated by 7: [7, 0, 1, 2, 3, 4, 5, 6]

//	**Problem: Search in Rotated Sorted Array**

	public static void SearchInRotatedSortedArray(int[] nums,int target ) {

		int left = 0;
		int right = nums.length - 1;

		while (left < right) {

			int mid = (left + right) / 2;

			if (nums[mid] == target) {

				System.out.println(mid);
			}

			if (nums[mid + 1] >= target && nums[right] <= target) {
				left = mid + 1;

			} else {
				right = mid - 1;
			}

		}

	}

	public static void searchInRotatedSorted() {

		int[] nums = { 4, 5, 6, 7, 0, 1, 2 };

		int mid = nums.length / 2;

		System.out.println(mid + ":" + nums[mid]);

	}

	public static void main(String[] args) {

//		int arr[] = { 2, 7, 11, 15 };
//		int sum = 18;
//		sumArray(arr, sum);

		searchInRotatedSorted();

	}

}
