/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
       if(lists == null || lists.length == 0) return null ;
       return mergesort(lists,0,lists.length-1);
    }
    public ListNode mergesort(ListNode[] lists, int left, int right){
        if (left == right)
            return lists[left];
        int mid = left+(right - left)/2;
        ListNode l1 = mergesort(lists, left, mid);
        ListNode l2 = mergesort(lists, mid + 1, right);
        return merge(l1, l2);
    }
    public ListNode merge(ListNode i, ListNode j){
        ListNode dummy = new ListNode (0);
        ListNode temp = dummy;
        while(i!= null && j != null){
            if(i.val<=j.val) {
                temp.next = i;
                i = i.next;
            }
            else{
                temp.next = j;
                j = j.next;
            }
            temp = temp.next;
        } 
        if(i!=null){
            temp.next = i;
        }
        else if(j!= null){
            temp.next = j;
        }
        return dummy.next;
    }
}