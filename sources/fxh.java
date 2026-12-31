// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fxh {
    public static ij7 a(ec3 ec3Var, boolean z, boolean z2) {
        ij7 E0 = new lh3((byte) 12).E0(ec3Var, !z ? ep5.b : z2 ? ep5.c : null, 0);
        if (E0 == null || E0.a.length == 0) {
            return null;
        }
        return E0;
    }

    public static nw3 b(h48 h48Var) {
        h48Var.O(1);
        int D = h48Var.D();
        long j = h48Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = h48Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = h48Var.u();
            h48Var.O(2);
            i2++;
        }
        h48Var.O((int) (j - h48Var.b));
        return new nw3(jArr, jArr2, (byte) 6);
    }
}
