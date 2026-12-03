// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class hld {
    public static dw4[] a(dw4[] dw4VarArr, dw4[] dw4VarArr2, long[] jArr) {
        int i;
        dw4[] dw4VarArr3 = (dw4[]) dw4VarArr2.clone();
        Arrays.sort(dw4VarArr3, new b23((byte) 22));
        long[] jArr2 = new long[dw4VarArr3.length];
        for (int i2 = 0; i2 < dw4VarArr3.length; i2++) {
            jArr2[i2] = dw4VarArr3[i2].b();
        }
        dw4[] dw4VarArr4 = new dw4[dw4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (dw4 dw4Var : dw4VarArr) {
            long b = dw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (dw4Var.c(dw4VarArr3[binarySearch])) {
                    dw4VarArr3[binarySearch] = dw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    dw4VarArr4[i3] = dw4Var;
                    i3++;
                }
                z = true;
            }
        }
        dw4[] dw4VarArr5 = new dw4[dw4VarArr3.length];
        int i4 = 0;
        for (dw4 dw4Var2 : dw4VarArr3) {
            if (Arrays.binarySearch(jArr, dw4Var2.b()) >= 0) {
                dw4VarArr5[i4] = dw4Var2;
                i4++;
            }
        }
        b23 b23Var = dw4.k;
        Arrays.sort(dw4VarArr5, 0, i4, b23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                dw4 dw4Var3 = dw4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(dw4VarArr, dw4Var3, b23Var);
                i = (binarySearch2 >= 0 && dw4VarArr[binarySearch2] == dw4Var3) ? i + 1 : 0;
            }
            return dw4VarArr;
        }
        return dx4.e(dw4VarArr4, i3, dw4VarArr5, 0, i4);
    }
}
