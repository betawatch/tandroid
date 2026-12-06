// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class cnd {
    public static sw4[] a(sw4[] sw4VarArr, sw4[] sw4VarArr2, long[] jArr) {
        int i;
        sw4[] sw4VarArr3 = (sw4[]) sw4VarArr2.clone();
        Arrays.sort(sw4VarArr3, new g23((byte) 22));
        long[] jArr2 = new long[sw4VarArr3.length];
        for (int i2 = 0; i2 < sw4VarArr3.length; i2++) {
            jArr2[i2] = sw4VarArr3[i2].b();
        }
        sw4[] sw4VarArr4 = new sw4[sw4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (sw4 sw4Var : sw4VarArr) {
            long b = sw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (sw4Var.c(sw4VarArr3[binarySearch])) {
                    sw4VarArr3[binarySearch] = sw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    sw4VarArr4[i3] = sw4Var;
                    i3++;
                }
                z = true;
            }
        }
        sw4[] sw4VarArr5 = new sw4[sw4VarArr3.length];
        int i4 = 0;
        for (sw4 sw4Var2 : sw4VarArr3) {
            if (Arrays.binarySearch(jArr, sw4Var2.b()) >= 0) {
                sw4VarArr5[i4] = sw4Var2;
                i4++;
            }
        }
        g23 g23Var = sw4.k;
        Arrays.sort(sw4VarArr5, 0, i4, g23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                sw4 sw4Var3 = sw4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(sw4VarArr, sw4Var3, g23Var);
                i = (binarySearch2 >= 0 && sw4VarArr[binarySearch2] == sw4Var3) ? i + 1 : 0;
            }
            return sw4VarArr;
        }
        return tx4.e(sw4VarArr4, i3, sw4VarArr5, 0, i4);
    }
}
