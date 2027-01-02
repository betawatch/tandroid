// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class jng {
    public static fu4[] a(fu4[] fu4VarArr, fu4[] fu4VarArr2, long[] jArr) {
        int i;
        fu4[] fu4VarArr3 = (fu4[]) fu4VarArr2.clone();
        Arrays.sort(fu4VarArr3, new mz2((byte) 23));
        long[] jArr2 = new long[fu4VarArr3.length];
        for (int i2 = 0; i2 < fu4VarArr3.length; i2++) {
            jArr2[i2] = fu4VarArr3[i2].b();
        }
        fu4[] fu4VarArr4 = new fu4[fu4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (fu4 fu4Var : fu4VarArr) {
            long b = fu4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (fu4Var.c(fu4VarArr3[binarySearch])) {
                    fu4VarArr3[binarySearch] = fu4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    fu4VarArr4[i3] = fu4Var;
                    i3++;
                }
                z = true;
            }
        }
        fu4[] fu4VarArr5 = new fu4[fu4VarArr3.length];
        int i4 = 0;
        for (fu4 fu4Var2 : fu4VarArr3) {
            if (Arrays.binarySearch(jArr, fu4Var2.b()) >= 0) {
                fu4VarArr5[i4] = fu4Var2;
                i4++;
            }
        }
        mz2 mz2Var = fu4.k;
        Arrays.sort(fu4VarArr5, 0, i4, mz2Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                fu4 fu4Var3 = fu4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(fu4VarArr, fu4Var3, mz2Var);
                i = (binarySearch2 >= 0 && fu4VarArr[binarySearch2] == fu4Var3) ? i + 1 : 0;
            }
            return fu4VarArr;
        }
        return ev4.e(fu4VarArr4, i3, fu4VarArr5, 0, i4);
    }
}
