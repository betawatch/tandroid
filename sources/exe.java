// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class exe {
    public static nm7 a(yd3 yd3Var, boolean z, boolean z2) {
        nm7 p0 = new w64((byte) 10).p0(yd3Var, !z ? is5.b : z2 ? is5.c : null, 0);
        if (p0 == null || p0.a.length == 0) {
            return null;
        }
        return p0;
    }

    public static x37 b(v68 v68Var) {
        v68Var.O(1);
        int D = v68Var.D();
        long j = v68Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = v68Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = v68Var.u();
            v68Var.O(2);
            i2++;
        }
        v68Var.O((int) (j - v68Var.b));
        return new x37(jArr, jArr2, false, (byte) 27);
    }
}
