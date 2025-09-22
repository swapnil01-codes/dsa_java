import java.util.Arrays;

class Solutions {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1}; // Should never reach here
    }

    public static void main(String[] args) {
        Solutions sol = new Solutions();

        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = sol.twoSum(nums, target);

        System.out.println("Output: " + Arrays.toString(result)); // Output: [0,1]
    }
}
