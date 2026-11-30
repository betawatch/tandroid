// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ioe {
    public static ch7 a(lb3 lb3Var, boolean z, boolean z2) {
        ch7 c0 = new jj3((byte) 12).c0(lb3Var, !z ? um5.b : z2 ? um5.c : null, 0);
        if (c0 == null || c0.a.length == 0) {
            return null;
        }
        return c0;
    }

    public static th2 b(b08 b08Var) {
        b08Var.O(1);
        int D = b08Var.D();
        long j = b08Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = b08Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = b08Var.u();
            b08Var.O(2);
            i2++;
        }
        b08Var.O((int) (j - b08Var.b));
        return new th2(jArr, jArr2, (byte) 29);
    }
}
