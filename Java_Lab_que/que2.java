package Java_Lab_que;
import java.util.Scanner;

public class que2 {
    private static class Node {
        int value;
        Node prev;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node node = new Node(scanner.nextInt());
            node.prev = tail;
            if (tail == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        Node newHead = new Node(x);
        newHead.next = head;
        if (head == null) {
            tail = newHead;
        } else {
            head.prev = newHead;
        }
        head = newHead;

        Node newTail = new Node(y);
        newTail.prev = tail;
        if (tail == null) {
            head = newTail;
        } else {
            tail.next = newTail;
        }
        tail = newTail;

        StringBuilder forward = new StringBuilder();
        for (Node current = head; current != null; current = current.next) {
            if (forward.length() > 0) {
                forward.append(' ');
            }
            forward.append(current.value);
        }

        StringBuilder backward = new StringBuilder();
        for (Node current = tail; current != null; current = current.prev) {
            if (backward.length() > 0) {
                backward.append(' ');
            }
            backward.append(current.value);
        }

        System.out.println(forward);
        System.out.println(backward);
        scanner.close();
    }
}
