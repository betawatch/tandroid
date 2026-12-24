// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class l2e {
    public static u25[] a(u25[] u25VarArr, u25[] u25VarArr2, long[] jArr) {
        int i;
        u25[] u25VarArr3 = (u25[]) u25VarArr2.clone();
        Arrays.sort(u25VarArr3, new d53((byte) 22));
        long[] jArr2 = new long[u25VarArr3.length];
        for (int i2 = 0; i2 < u25VarArr3.length; i2++) {
            jArr2[i2] = u25VarArr3[i2].b();
        }
        u25[] u25VarArr4 = new u25[u25VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (u25 u25Var : u25VarArr) {
            long b = u25Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (u25Var.c(u25VarArr3[binarySearch])) {
                    u25VarArr3[binarySearch] = u25Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    u25VarArr4[i3] = u25Var;
                    i3++;
                }
                z = true;
            }
        }
        u25[] u25VarArr5 = new u25[u25VarArr3.length];
        int i4 = 0;
        for (u25 u25Var2 : u25VarArr3) {
            if (Arrays.binarySearch(jArr, u25Var2.b()) >= 0) {
                u25VarArr5[i4] = u25Var2;
                i4++;
            }
        }
        d53 d53Var = u25.k;
        Arrays.sort(u25VarArr5, 0, i4, d53Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                u25 u25Var3 = u25VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(u25VarArr, u25Var3, d53Var);
                i = (binarySearch2 >= 0 && u25VarArr[binarySearch2] == u25Var3) ? i + 1 : 0;
            }
            return u25VarArr;
        }
        return t35.e(u25VarArr4, i3, u25VarArr5, 0, i4);
    }
}
