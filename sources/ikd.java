// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class ikd {
    public static kv4[] a(kv4[] kv4VarArr, kv4[] kv4VarArr2, long[] jArr) {
        int i;
        kv4[] kv4VarArr3 = (kv4[]) kv4VarArr2.clone();
        Arrays.sort(kv4VarArr3, new i13((byte) 22));
        long[] jArr2 = new long[kv4VarArr3.length];
        for (int i2 = 0; i2 < kv4VarArr3.length; i2++) {
            jArr2[i2] = kv4VarArr3[i2].b();
        }
        kv4[] kv4VarArr4 = new kv4[kv4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (kv4 kv4Var : kv4VarArr) {
            long b = kv4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (kv4Var.c(kv4VarArr3[binarySearch])) {
                    kv4VarArr3[binarySearch] = kv4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    kv4VarArr4[i3] = kv4Var;
                    i3++;
                }
                z = true;
            }
        }
        kv4[] kv4VarArr5 = new kv4[kv4VarArr3.length];
        int i4 = 0;
        for (kv4 kv4Var2 : kv4VarArr3) {
            if (Arrays.binarySearch(jArr, kv4Var2.b()) >= 0) {
                kv4VarArr5[i4] = kv4Var2;
                i4++;
            }
        }
        i13 i13Var = kv4.k;
        Arrays.sort(kv4VarArr5, 0, i4, i13Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                kv4 kv4Var3 = kv4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(kv4VarArr, kv4Var3, i13Var);
                i = (binarySearch2 >= 0 && kv4VarArr[binarySearch2] == kv4Var3) ? i + 1 : 0;
            }
            return kv4VarArr;
        }
        return jw4.e(kv4VarArr4, i3, kv4VarArr5, 0, i4);
    }
}
