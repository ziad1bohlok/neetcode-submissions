class Solution {
    public boolean isValidSudoku(char[][] board) {
         HashSet<String> seen = new HashSet<>();
         for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                char val = board[r][c];

                if (val == '.') {
                    continue;
                }

                if (!seen.add(val + " row " + r) ||
                    !seen.add(val + " col " + c) ||
                    !seen.add(val + " box " + r / 3 + "-" + c / 3)) {
                    return false;
                }
            }
        }


      
      return true;
    }




    public char [][] tosquare(char[] boardelement){
        int position=0;
        char [] [] square=new char[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                square[i][j]=boardelement[position++];
            }
          }
          return square;
        }

        

    }

