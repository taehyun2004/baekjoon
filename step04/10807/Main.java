import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int count = 0;

		int[] arr = new int[n];

		for (int i = 0; i < n; i++) {
			arr[i] = scan.nextInt();
		}

		int b = scan.nextInt();

		for (int j = 0; j < n; j++) {
			if (arr[j] == b) {
				count++;
			}
		}
		System.out.println(count);
	}
}
