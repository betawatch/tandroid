// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class hld {
    public static fw4[] a(fw4[] fw4VarArr, fw4[] fw4VarArr2, long[] jArr) {
        int i;
        fw4[] fw4VarArr3 = (fw4[]) fw4VarArr2.clone();
        Arrays.sort(fw4VarArr3, new c23((byte) 22));
        long[] jArr2 = new long[fw4VarArr3.length];
        for (int i2 = 0; i2 < fw4VarArr3.length; i2++) {
            jArr2[i2] = fw4VarArr3[i2].b();
        }
        fw4[] fw4VarArr4 = new fw4[fw4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (fw4 fw4Var : fw4VarArr) {
            long b = fw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (fw4Var.c(fw4VarArr3[binarySearch])) {
                    fw4VarArr3[binarySearch] = fw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    fw4VarArr4[i3] = fw4Var;
                    i3++;
                }
                z = true;
            }
        }
        fw4[] fw4VarArr5 = new fw4[fw4VarArr3.length];
        int i4 = 0;
        for (fw4 fw4Var2 : fw4VarArr3) {
            if (Arrays.binarySearch(jArr, fw4Var2.b()) >= 0) {
                fw4VarArr5[i4] = fw4Var2;
                i4++;
            }
        }
        c23 c23Var = fw4.k;
        Arrays.sort(fw4VarArr5, 0, i4, c23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                fw4 fw4Var3 = fw4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(fw4VarArr, fw4Var3, c23Var);
                i = (binarySearch2 >= 0 && fw4VarArr[binarySearch2] == fw4Var3) ? i + 1 : 0;
            }
            return fw4VarArr;
        }
        return fx4.e(fw4VarArr4, i3, fw4VarArr5, 0, i4);
    }
}
