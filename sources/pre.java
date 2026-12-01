// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class pre {
    public static gj7 a(ic3 ic3Var, boolean z, boolean z2) {
        gj7 P = new eo3((byte) 11).P(ic3Var, !z ? vo5.b : z2 ? vo5.c : null, 0);
        if (P == null || P.a.length == 0) {
            return null;
        }
        return P;
    }

    public static t07 b(n28 n28Var) {
        n28Var.O(1);
        int D = n28Var.D();
        long j = n28Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = n28Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = n28Var.u();
            n28Var.O(2);
            i2++;
        }
        n28Var.O((int) (j - n28Var.b));
        return new t07(jArr, jArr2, false, (byte) 28);
    }
}
