// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class ond {
    public static vw4[] a(vw4[] vw4VarArr, vw4[] vw4VarArr2, long[] jArr) {
        int i;
        vw4[] vw4VarArr3 = (vw4[]) vw4VarArr2.clone();
        Arrays.sort(vw4VarArr3, new j23((byte) 22));
        long[] jArr2 = new long[vw4VarArr3.length];
        for (int i2 = 0; i2 < vw4VarArr3.length; i2++) {
            jArr2[i2] = vw4VarArr3[i2].b();
        }
        vw4[] vw4VarArr4 = new vw4[vw4VarArr.length];
        int i3 = 0;
        boolean z = false;
        for (vw4 vw4Var : vw4VarArr) {
            long b = vw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (vw4Var.c(vw4VarArr3[binarySearch])) {
                    vw4VarArr3[binarySearch] = vw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    vw4VarArr4[i3] = vw4Var;
                    i3++;
                }
                z = true;
            }
        }
        vw4[] vw4VarArr5 = new vw4[vw4VarArr3.length];
        int i4 = 0;
        for (vw4 vw4Var2 : vw4VarArr3) {
            if (Arrays.binarySearch(jArr, vw4Var2.b()) >= 0) {
                vw4VarArr5[i4] = vw4Var2;
                i4++;
            }
        }
        j23 j23Var = vw4.k;
        Arrays.sort(vw4VarArr5, 0, i4, j23Var);
        if (!z) {
            for (0; i < i4; i + 1) {
                vw4 vw4Var3 = vw4VarArr5[i];
                int binarySearch2 = Arrays.binarySearch(vw4VarArr, vw4Var3, j23Var);
                i = (binarySearch2 >= 0 && vw4VarArr[binarySearch2] == vw4Var3) ? i + 1 : 0;
            }
            return vw4VarArr;
        }
        return vx4.e(vw4VarArr4, i3, vw4VarArr5, 0, i4);
    }
}
