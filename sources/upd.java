// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class upd {
    public static nx4[] a(nx4[] nx4VarArr, nx4[] nx4VarArr2, long[] jArr) {
        int i;
        nx4[] nx4VarArr3 = (nx4[]) nx4VarArr2.clone();
        Arrays.sort(nx4VarArr3, new v23((byte) 22));
        long[] jArr2 = new long[nx4VarArr3.length];
        for (int i2 = 0; i2 < nx4VarArr3.length; i2++) {
            jArr2[i2] = nx4VarArr3[i2].b();
        }
        nx4[] nx4VarArr4 = new nx4[nx4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (nx4 nx4Var : nx4VarArr) {
            long b = nx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (nx4Var.c(nx4VarArr3[binarySearch])) {
                    nx4VarArr3[binarySearch] = nx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    nx4VarArr4[i3] = nx4Var;
                    i3++;
                }
                z = true;
            }
        }
        nx4[] nx4VarArr5 = new nx4[nx4VarArr3.length];
        int i4 = 0;
        for (nx4 nx4Var2 : nx4VarArr3) {
            if (Arrays.binarySearch(jArr, nx4Var2.b()) >= 0) {
                nx4VarArr5[i4] = nx4Var2;
                i4++;
            }
        }
        v23 v23Var = nx4.k;
        Arrays.sort(nx4VarArr5, 0, i4, v23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                nx4 nx4Var3 = nx4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(nx4VarArr, nx4Var3, v23Var);
                i = (binarySearch2 >= 0 && nx4VarArr[binarySearch2] == nx4Var3) ? i + 1 : 0;
            }
            return nx4VarArr;
        }
        return oy4.e(nx4VarArr4, i3, nx4VarArr5, 0, i4);
    }
}
