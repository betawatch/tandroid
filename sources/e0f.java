// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class e0f {
    public static pn7 a(sd3 sd3Var, boolean z, boolean z2) {
        pn7 G0 = new zd3((byte) 15).G0(sd3Var, !z ? ts5.b : z2 ? ts5.c : null, 0);
        if (G0 == null || G0.a.length == 0) {
            return null;
        }
        return G0;
    }

    public static a57 b(m88 m88Var) {
        m88Var.O(1);
        int D = m88Var.D();
        long j = m88Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = m88Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = m88Var.u();
            m88Var.O(2);
            i2++;
        }
        m88Var.O((int) (j - m88Var.b));
        return new a57(jArr, jArr2, false, (byte) 28);
    }
}
