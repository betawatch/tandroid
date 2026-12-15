// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class cxe {
    public static lm7 a(yd3 yd3Var, boolean z, boolean z2) {
        lm7 p0 = new w64((byte) 10).p0(yd3Var, !z ? gs5.b : z2 ? gs5.c : null, 0);
        if (p0 == null || p0.a.length == 0) {
            return null;
        }
        return p0;
    }

    public static v37 b(t68 t68Var) {
        t68Var.O(1);
        int D = t68Var.D();
        long j = t68Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = t68Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = t68Var.u();
            t68Var.O(2);
            i2++;
        }
        t68Var.O((int) (j - t68Var.b));
        return new v37(jArr, jArr2, false, (byte) 27);
    }
}
