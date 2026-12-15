// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class spd {
    public static lx4[] a(lx4[] lx4VarArr, lx4[] lx4VarArr2, long[] jArr) {
        int i;
        lx4[] lx4VarArr3 = (lx4[]) lx4VarArr2.clone();
        Arrays.sort(lx4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[lx4VarArr3.length];
        for (int i2 = 0; i2 < lx4VarArr3.length; i2++) {
            jArr2[i2] = lx4VarArr3[i2].b();
        }
        lx4[] lx4VarArr4 = new lx4[lx4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (lx4 lx4Var : lx4VarArr) {
            long b = lx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (lx4Var.c(lx4VarArr3[binarySearch])) {
                    lx4VarArr3[binarySearch] = lx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    lx4VarArr4[i3] = lx4Var;
                    i3++;
                }
                z = true;
            }
        }
        lx4[] lx4VarArr5 = new lx4[lx4VarArr3.length];
        int i4 = 0;
        for (lx4 lx4Var2 : lx4VarArr3) {
            if (Arrays.binarySearch(jArr, lx4Var2.b()) >= 0) {
                lx4VarArr5[i4] = lx4Var2;
                i4++;
            }
        }
        v23 v23Var = lx4.k;
        Arrays.sort(lx4VarArr5, 0, i4, v23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                lx4 lx4Var3 = lx4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(lx4VarArr, lx4Var3, v23Var);
                i = (binarySearch2 >= 0 && lx4VarArr[binarySearch2] == lx4Var3) ? i + 1 : 0;
            }
            return lx4VarArr;
        }
        return my4.e(lx4VarArr4, i3, lx4VarArr5, 0, i4);
    }
}
