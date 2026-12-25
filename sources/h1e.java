// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class h1e {
    public static s25[] a(s25[] s25VarArr, s25[] s25VarArr2, long[] jArr) {
        int i;
        s25[] s25VarArr3 = (s25[]) s25VarArr2.clone();
        Arrays.sort(s25VarArr3, new b53((byte) 22));
        long[] jArr2 = new long[s25VarArr3.length];
        for (int i2 = 0; i2 < s25VarArr3.length; i2++) {
            jArr2[i2] = s25VarArr3[i2].b();
        }
        s25[] s25VarArr4 = new s25[s25VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (s25 s25Var : s25VarArr) {
            long b = s25Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (s25Var.c(s25VarArr3[binarySearch])) {
                    s25VarArr3[binarySearch] = s25Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    s25VarArr4[i3] = s25Var;
                    i3++;
                }
                z = true;
            }
        }
        s25[] s25VarArr5 = new s25[s25VarArr3.length];
        int i4 = 0;
        for (s25 s25Var2 : s25VarArr3) {
            if (Arrays.binarySearch(jArr, s25Var2.b()) >= 0) {
                s25VarArr5[i4] = s25Var2;
                i4++;
            }
        }
        b53 b53Var = s25.k;
        Arrays.sort(s25VarArr5, 0, i4, b53Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                s25 s25Var3 = s25VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(s25VarArr, s25Var3, b53Var);
                i = (binarySearch2 >= 0 && s25VarArr[binarySearch2] == s25Var3) ? i + 1 : 0;
            }
            return s25VarArr;
        }
        return r35.e(s25VarArr4, i3, s25VarArr5, 0, i4);
    }
}
