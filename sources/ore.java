// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ore {
    public static gj7 a(ic3 ic3Var, boolean z, boolean z2) {
        gj7 P = new fo3((byte) 11).P(ic3Var, !z ? wo5.b : z2 ? wo5.c : null, 0);
        if (P == null || P.a.length == 0) {
            return null;
        }
        return P;
    }

    public static u07 b(m28 m28Var) {
        m28Var.O(1);
        int D = m28Var.D();
        long j = m28Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = m28Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = m28Var.u();
            m28Var.O(2);
            i2++;
        }
        m28Var.O((int) (j - m28Var.b));
        return new u07(jArr, jArr2, false, (byte) 28);
    }
}
