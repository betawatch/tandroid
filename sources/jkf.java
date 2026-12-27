// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class jkf {
    public static n25[] a(n25[] n25VarArr, n25[] n25VarArr2, long[] jArr) {
        int i;
        n25[] n25VarArr3 = (n25[]) n25VarArr2.clone();
        Arrays.sort(n25VarArr3, new u43((byte) 22));
        long[] jArr2 = new long[n25VarArr3.length];
        for (int i2 = 0; i2 < n25VarArr3.length; i2++) {
            jArr2[i2] = n25VarArr3[i2].b();
        }
        n25[] n25VarArr4 = new n25[n25VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (n25 n25Var : n25VarArr) {
            long b = n25Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (n25Var.c(n25VarArr3[binarySearch])) {
                    n25VarArr3[binarySearch] = n25Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    n25VarArr4[i3] = n25Var;
                    i3++;
                }
                z = true;
            }
        }
        n25[] n25VarArr5 = new n25[n25VarArr3.length];
        int i4 = 0;
        for (n25 n25Var2 : n25VarArr3) {
            if (Arrays.binarySearch(jArr, n25Var2.b()) >= 0) {
                n25VarArr5[i4] = n25Var2;
                i4++;
            }
        }
        u43 u43Var = n25.k;
        Arrays.sort(n25VarArr5, 0, i4, u43Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                n25 n25Var3 = n25VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(n25VarArr, n25Var3, u43Var);
                i = (binarySearch2 >= 0 && n25VarArr[binarySearch2] == n25Var3) ? i + 1 : 0;
            }
            return n25VarArr;
        }
        return n35.e(n25VarArr4, i3, n25VarArr5, 0, i4);
    }
}
