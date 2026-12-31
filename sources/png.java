// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class png {
    public static zv4[] a(zv4[] zv4VarArr, zv4[] zv4VarArr2, long[] jArr) {
        int i;
        zv4[] zv4VarArr3 = (zv4[]) zv4VarArr2.clone();
        Arrays.sort(zv4VarArr3, new m03((byte) 23));
        long[] jArr2 = new long[zv4VarArr3.length];
        for (int i2 = 0; i2 < zv4VarArr3.length; i2++) {
            jArr2[i2] = zv4VarArr3[i2].b();
        }
        zv4[] zv4VarArr4 = new zv4[zv4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (zv4 zv4Var : zv4VarArr) {
            long b = zv4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (zv4Var.c(zv4VarArr3[binarySearch])) {
                    zv4VarArr3[binarySearch] = zv4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    zv4VarArr4[i3] = zv4Var;
                    i3++;
                }
                z = true;
            }
        }
        zv4[] zv4VarArr5 = new zv4[zv4VarArr3.length];
        int i4 = 0;
        for (zv4 zv4Var2 : zv4VarArr3) {
            if (Arrays.binarySearch(jArr, zv4Var2.b()) >= 0) {
                zv4VarArr5[i4] = zv4Var2;
                i4++;
            }
        }
        m03 m03Var = zv4.k;
        Arrays.sort(zv4VarArr5, 0, i4, m03Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                zv4 zv4Var3 = zv4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(zv4VarArr, zv4Var3, m03Var);
                i = (binarySearch2 >= 0 && zv4VarArr[binarySearch2] == zv4Var3) ? i + 1 : 0;
            }
            return zv4VarArr;
        }
        return yw4.e(zv4VarArr4, i3, zv4VarArr5, 0, i4);
    }
}
