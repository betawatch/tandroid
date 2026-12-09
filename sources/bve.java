// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class bve {
    public static xl7 a(md3 md3Var, boolean z, boolean z2) {
        xl7 e0 = new cv4((byte) 6).e0(md3Var, !z ? jr5.b : z2 ? jr5.c : null, 0);
        if (e0 == null || e0.a.length == 0) {
            return null;
        }
        return e0;
    }

    public static i37 b(z58 z58Var) {
        z58Var.O(1);
        int D = z58Var.D();
        long j = z58Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = z58Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = z58Var.u();
            z58Var.O(2);
            i2++;
        }
        z58Var.O((int) (j - z58Var.b));
        return new i37(jArr, jArr2, false, (byte) 27);
    }
}
