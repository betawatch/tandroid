// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class iue {
    public static rk7 a(hd3 hd3Var, boolean z, boolean z2) {
        rk7 Z = new pm4((byte) 7).Z(hd3Var, !z ? fq5.b : z2 ? fq5.c : null, 0);
        if (Z == null || Z.a.length == 0) {
            return null;
        }
        return Z;
    }

    public static e27 b(r48 r48Var) {
        r48Var.O(1);
        int D = r48Var.D();
        long j = r48Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = r48Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = r48Var.u();
            r48Var.O(2);
            i2++;
        }
        r48Var.O((int) (j - r48Var.b));
        return new e27(jArr, jArr2, false, (byte) 27);
    }
}
