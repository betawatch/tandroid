// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class ild {
    public static ew4[] a(ew4[] ew4VarArr, ew4[] ew4VarArr2, long[] jArr) {
        int i;
        ew4[] ew4VarArr3 = (ew4[]) ew4VarArr2.clone();
        Arrays.sort(ew4VarArr3, new b23((byte) 22));
        long[] jArr2 = new long[ew4VarArr3.length];
        for (int i2 = 0; i2 < ew4VarArr3.length; i2++) {
            jArr2[i2] = ew4VarArr3[i2].b();
        }
        ew4[] ew4VarArr4 = new ew4[ew4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (ew4 ew4Var : ew4VarArr) {
            long b = ew4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (ew4Var.c(ew4VarArr3[binarySearch])) {
                    ew4VarArr3[binarySearch] = ew4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    ew4VarArr4[i3] = ew4Var;
                    i3++;
                }
                z = true;
            }
        }
        ew4[] ew4VarArr5 = new ew4[ew4VarArr3.length];
        int i4 = 0;
        for (ew4 ew4Var2 : ew4VarArr3) {
            if (Arrays.binarySearch(jArr, ew4Var2.b()) >= 0) {
                ew4VarArr5[i4] = ew4Var2;
                i4++;
            }
        }
        b23 b23Var = ew4.k;
        Arrays.sort(ew4VarArr5, 0, i4, b23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                ew4 ew4Var3 = ew4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(ew4VarArr, ew4Var3, b23Var);
                i = (binarySearch2 >= 0 && ew4VarArr[binarySearch2] == ew4Var3) ? i + 1 : 0;
            }
            return ew4VarArr;
        }
        return ex4.e(ew4VarArr4, i3, ew4VarArr5, 0, i4);
    }
}
