// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class qpd {
    public static kx4[] a(kx4[] kx4VarArr, kx4[] kx4VarArr2, long[] jArr) {
        int i;
        kx4[] kx4VarArr3 = (kx4[]) kx4VarArr2.clone();
        Arrays.sort(kx4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[kx4VarArr3.length];
        for (int i2 = 0; i2 < kx4VarArr3.length; i2++) {
            jArr2[i2] = kx4VarArr3[i2].b();
        }
        kx4[] kx4VarArr4 = new kx4[kx4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (kx4 kx4Var : kx4VarArr) {
            long b = kx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (kx4Var.c(kx4VarArr3[binarySearch])) {
                    kx4VarArr3[binarySearch] = kx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    kx4VarArr4[i3] = kx4Var;
                    i3++;
                }
                z = true;
            }
        }
        kx4[] kx4VarArr5 = new kx4[kx4VarArr3.length];
        int i4 = 0;
        for (kx4 kx4Var2 : kx4VarArr3) {
            if (Arrays.binarySearch(jArr, kx4Var2.b()) >= 0) {
                kx4VarArr5[i4] = kx4Var2;
                i4++;
            }
        }
        v23 v23Var = kx4.k;
        Arrays.sort(kx4VarArr5, 0, i4, v23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                kx4 kx4Var3 = kx4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(kx4VarArr, kx4Var3, v23Var);
                i = (binarySearch2 >= 0 && kx4VarArr[binarySearch2] == kx4Var3) ? i + 1 : 0;
            }
            return kx4VarArr;
        }
        return ly4.e(kx4VarArr4, i3, kx4VarArr5, 0, i4);
    }
}
