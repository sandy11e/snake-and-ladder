import java.util.Random;
import java.util.Scanner;

public class SnakeAndLadderTwoPlayer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int p1Pos = 0, p2Pos = 0;
        String p1, p2;

        System.out.print("Player 1, enter your name: ");
        p1 = sc.nextLine();
        System.out.print("Player 2, enter your name: ");
        p2 = sc.nextLine();

        System.out.println("\n--- Game Start ---");

        while (p1Pos < 100 && p2Pos < 100) {
            System.out.println("\n" + p1 + "'s turn. Press Enter to roll dice.");
            sc.nextLine();
            int dice = rand.nextInt(6) + 1;
            System.out.println(p1 + " rolled: " + dice);
            p1Pos += dice;
            if (p1Pos > 100) p1Pos -= dice;

            if (p1Pos == 4) p1Pos = 14;
            if (p1Pos == 9) p1Pos = 31;
            if (p1Pos == 20) p1Pos = 38;
            if (p1Pos == 28) p1Pos = 84;
            if (p1Pos == 40) p1Pos = 59;
            if (p1Pos == 51) p1Pos = 67;
            if (p1Pos == 63) p1Pos = 81;
            if (p1Pos == 71) p1Pos = 91;

            if (p1Pos == 17) p1Pos = 7;
            if (p1Pos == 54) p1Pos = 25;
            if (p1Pos == 62) p1Pos = 19;
            if (p1Pos == 93) p1Pos = 73;
            if (p1Pos == 95) p1Pos = 60;
            if (p1Pos == 98) p1Pos = 79;

            System.out.println(p1 + " position: " + p1Pos);
            if (p1Pos == 100) { System.out.println("\n" + p1 + " wins!"); break; }

            System.out.println("\n" + p2 + "'s turn. Press Enter to roll dice.");
            sc.nextLine();
            dice = rand.nextInt(6) + 1;
            System.out.println(p2 + " rolled: " + dice);
            p2Pos += dice;
            if (p2Pos > 100) p2Pos -= dice;

            if (p2Pos == 4) p2Pos = 14;
            if (p2Pos == 9) p2Pos = 31;
            if (p2Pos == 20) p2Pos = 38;
            if (p2Pos == 28) p2Pos = 84;
            if (p2Pos == 40) p2Pos = 59;
            if (p2Pos == 51) p2Pos = 67;
            if (p2Pos == 63) p2Pos = 81;
            if (p2Pos == 71) p2Pos = 91;

            if (p2Pos == 17) p2Pos = 7;
            if (p2Pos == 54) p2Pos = 25;
            if (p2Pos == 62) p2Pos = 19;
            if (p2Pos == 93) p2Pos = 73;
            if (p2Pos == 95) p2Pos = 60;
            if (p2Pos == 98) p2Pos = 79;

            System.out.println(p2 + " position: " + p2Pos);
            if (p2Pos == 100) { System.out.println("\n" + p2 + " wins!"); break; }
        }

        sc.close();
    }
}
