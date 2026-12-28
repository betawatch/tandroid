// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class clh {
    public static jm7 a(sd3 sd3Var, boolean z, boolean z2) {
        jm7 u = new bf3((byte) 13).u(sd3Var, !z ? js5.b : z2 ? js5.c : null, 0);
        if (u == null || u.a.length == 0) {
            return null;
        }
        return u;
    }

    public static jf4 b(z68 z68Var) {
        z68Var.O(1);
        int D = z68Var.D();
        long j = z68Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = z68Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = z68Var.u();
            z68Var.O(2);
            i2++;
        }
        z68Var.O((int) (j - z68Var.b));
        return new jf4(jArr, jArr2, (byte) 2);
    }
}
