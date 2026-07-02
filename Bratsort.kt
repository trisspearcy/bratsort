import kotlin.math.abs
import kotlin.system.exitProcess

fun main() {
    
    //A test list.
    val testList = listOf(2, 0, 6, 7, 1, 3, 5, 4)

    var steps = bratsort(testList)

    steps.forEach { s ->
        println(s[0].toString() + ", " + s[1].toString())
    }


}

//It's not my job to explain my code to you. Can't you read? 🖕😝

/* But if it were my job to, I'd say the following:
 * bratsort does not return a sorted list, it uses a
 * greedy algorithm to find a potential longest possible
 * list of swaps where each swap still decreases the
 * unsortedness of the list.
 *
 * tldr, it returns the brattiest possible way to sort your list.
 */
fun bratsort(list: List<Int>): List<List<Int>> {
    val returnList = mutableListOf<List<Int>>()

    /* "Every good sorting algorithm starts by sorting the list."
     *  - Tony Hoare, probably
     */

    val sortedList: List<Int> = list.sorted()
    val sortedListUnsort = unsortedness(sortedList, sortedList)
    val workingList: MutableList<Int> = list.toMutableList()
    var baseUnsort = unsortedness(list, sortedList)

    while (baseUnsort != sortedListUnsort) {
        /* How does a computer scientist keep
        * track of their weed stashes?
        *
        * Easily, they use a hash map!
        */

        //maps a swap to a new unsortedness value
        val swaps = mutableMapOf<List<Int>, Int>()

        //holder for whichever swap gets you closest to
        // baseUnsort while being at least one less
        var closestUnsortValSwap = listOf<Int>()

        for (i in 0..workingList.lastIndex) {
            for (j in 1..workingList.lastIndex) {

                val tList = workingList.toMutableList()
                val t = workingList[i]
                tList[i] = tList[j]
                tList[j] = t
                val usort = unsortedness(tList.toList(), sortedList)
                swaps[listOf(i, j)] = usort

                var addClosestUnswap = true
                if (usort >= baseUnsort) { addClosestUnswap = false }
                if (swaps[closestUnsortValSwap] != null) {
                    if (swaps[closestUnsortValSwap]!! > usort) { addClosestUnswap = false }
                }
                if (addClosestUnswap) { closestUnsortValSwap = listOf(i, j) }
            }
        }

        //makes the least best swap and adds it to the return list
        val t = workingList[closestUnsortValSwap[0]]
        workingList[closestUnsortValSwap[0]] = workingList[closestUnsortValSwap[1]]
        workingList[closestUnsortValSwap[1]] = t
        
	baseUnsort = unsortedness(workingList, sortedList)
        
	returnList.addLast(closestUnsortValSwap.toList())
    }

    return returnList.toList()
}



/* um. guessing best way to do this is to determine the (absolute) difference
 * in index between where each element is and where it should be, and then
 * add those all together. But I'm not a mathematician so 🤷🏽‍♀️
 */
private fun unsortedness(list: List<Int>, sortedList: List<Int>): Int {
    if (list.size != sortedList.size) return -1
    var unsortedness = 0
    list.forEachIndexed { i, e ->
        val indices = list.indices.filter { list[it] == e }
        val sortedIndices = sortedList.indices.filter { sortedList[it] == e }
        indices.forEachIndexed { j, f ->
            unsortedness += abs(indices[j] - sortedIndices[j])
        }
    }
    return unsortedness
}




/* actually sorts the list using the swaps given in
 * bratsort. kinda don't want to do this part b/c
 * it's boring, so I'll leave it as an exercise for the reader
 */

fun bratsortsort(list: List<Int>) {
}

