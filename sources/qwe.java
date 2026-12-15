// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class qwe {
    public static hm7 a(yd3 yd3Var, boolean z, boolean z2) {
        hm7 p0 = new t64((byte) 10).p0(yd3Var, !z ? ds5.b : z2 ? ds5.c : null, 0);
        if (p0 == null || p0.a.length == 0) {
            return null;
        }
        return p0;
    }

    public static r37 b(p68 p68Var) {
        p68Var.O(1);
        int D = p68Var.D();
        long j = p68Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = p68Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = p68Var.u();
            p68Var.O(2);
            i2++;
        }
        p68Var.O((int) (j - p68Var.b));
        return new r37(jArr, jArr2, false, (byte) 27);
    }
}
