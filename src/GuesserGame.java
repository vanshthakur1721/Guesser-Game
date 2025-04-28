import java.util.Scanner;

class Guesser{
    int GuesserNumber;

    public int takeNumberGuesser(){
        System.out.println("Guesser guess a Number : ");
        Scanner Scan = new Scanner(System.in);
        GuesserNumber = Scan.nextInt();

        return GuesserNumber ;
    }
}

class Player{
    int PlayerNumber;

    public int takeNumberPlayer(){
        System.out.println("Player guess a Number : ");
        Scanner Scan = new Scanner(System.in);
        PlayerNumber = Scan.nextInt();

        return PlayerNumber ;
    }
}


class Umpire{
    int NumberFromGuesser;
    int NumberFromPlayer1;
    int NumberFromPlayer2;
    int NumberFromPlayer3;

    void CollectFromGuesser(){
        Guesser g = new Guesser();
        NumberFromGuesser = g.takeNumberGuesser();
    }

    void CollectFromPlayer(){
        Player P1 = new Player();
        NumberFromPlayer1 = P1.takeNumberPlayer();

        Player P2 = new Player();
        NumberFromPlayer2 = P2.takeNumberPlayer();

        Player P3 = new Player();
        NumberFromPlayer3 = P3.takeNumberPlayer();
    }

    void compare(){
        if(NumberFromPlayer1==NumberFromGuesser){
            if(NumberFromPlayer2==NumberFromGuesser && NumberFromPlayer3==NumberFromGuesser){
                System.out.println("All Players won the game");
            }
            else if(NumberFromPlayer2==NumberFromGuesser){
                System.out.println("Player1 and Player2 won the game");
            }
            else if(NumberFromPlayer3==NumberFromGuesser){
                System.out.println("Player1 and Player3 won the game");
            }
            else{
                System.out.println("Only Player1 won the game");
            }
        } else if (NumberFromPlayer2==NumberFromGuesser) {
            if(NumberFromPlayer3==NumberFromGuesser){
                System.out.println("Player2 and Player3 won the game");
            }
            else{
                System.out.println("Only Player2 won the game");
            }
        } else if(NumberFromPlayer3==NumberFromGuesser){
            System.out.println("Only Player3 won the game");
        }else{
            System.out.println("No Player won the game");
        }
    }
}

public class GuesserGame {
    public static void main(String[] args) {

        Umpire U = new Umpire();
        U.CollectFromGuesser();
        U.CollectFromPlayer();
        U.compare();
    }
}