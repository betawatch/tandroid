// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class ejd {
    public static ou4[] a(ou4[] ou4VarArr, ou4[] ou4VarArr2, long[] jArr) {
        int i;
        ou4[] ou4VarArr3 = (ou4[]) ou4VarArr2.clone();
        Arrays.sort(ou4VarArr3, new p03((byte) 22));
        long[] jArr2 = new long[ou4VarArr3.length];
        for (int i2 = 0; i2 < ou4VarArr3.length; i2++) {
            jArr2[i2] = ou4VarArr3[i2].b();
        }
        ou4[] ou4VarArr4 = new ou4[ou4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (ou4 ou4Var : ou4VarArr) {
            long b = ou4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (ou4Var.c(ou4VarArr3[binarySearch])) {
                    ou4VarArr3[binarySearch] = ou4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    ou4VarArr4[i3] = ou4Var;
                    i3++;
                }
                z = true;
            }
        }
        ou4[] ou4VarArr5 = new ou4[ou4VarArr3.length];
        int i4 = 0;
        for (ou4 ou4Var2 : ou4VarArr3) {
            if (Arrays.binarySearch(jArr, ou4Var2.b()) >= 0) {
                ou4VarArr5[i4] = ou4Var2;
                i4++;
            }
        }
        p03 p03Var = ou4.k;
        Arrays.sort(ou4VarArr5, 0, i4, p03Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                ou4 ou4Var3 = ou4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(ou4VarArr, ou4Var3, p03Var);
                i = (binarySearch2 >= 0 && ou4VarArr[binarySearch2] == ou4Var3) ? i + 1 : 0;
            }
            return ou4VarArr;
        }
        return nv4.d(ou4VarArr4, i3, ou4VarArr5, 0, i4);
    }
}
