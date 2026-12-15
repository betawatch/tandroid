// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class gpd {
    public static ix4[] a(ix4[] ix4VarArr, ix4[] ix4VarArr2, long[] jArr) {
        int i;
        ix4[] ix4VarArr3 = (ix4[]) ix4VarArr2.clone();
        Arrays.sort(ix4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[ix4VarArr3.length];
        for (int i2 = 0; i2 < ix4VarArr3.length; i2++) {
            jArr2[i2] = ix4VarArr3[i2].b();
        }
        ix4[] ix4VarArr4 = new ix4[ix4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (ix4 ix4Var : ix4VarArr) {
            long b = ix4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (ix4Var.c(ix4VarArr3[binarySearch])) {
                    ix4VarArr3[binarySearch] = ix4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    ix4VarArr4[i3] = ix4Var;
                    i3++;
                }
                z = true;
            }
        }
        ix4[] ix4VarArr5 = new ix4[ix4VarArr3.length];
        int i4 = 0;
        for (ix4 ix4Var2 : ix4VarArr3) {
            if (Arrays.binarySearch(jArr, ix4Var2.b()) >= 0) {
                ix4VarArr5[i4] = ix4Var2;
                i4++;
            }
        }
        v23 v23Var = ix4.k;
        Arrays.sort(ix4VarArr5, 0, i4, v23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                ix4 ix4Var3 = ix4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(ix4VarArr, ix4Var3, v23Var);
                i = (binarySearch2 >= 0 && ix4VarArr[binarySearch2] == ix4Var3) ? i + 1 : 0;
            }
            return ix4VarArr;
        }
        return jy4.e(ix4VarArr4, i3, ix4VarArr5, 0, i4);
    }
}
