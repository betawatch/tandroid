// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class iqe {
    public static fi7 a(ob3 ob3Var, boolean z, boolean z2) {
        fi7 U = new h44((byte) 10).U(ob3Var, !z ? yn5.b : z2 ? yn5.c : null, 0);
        if (U == null || U.a.length == 0) {
            return null;
        }
        return U;
    }

    public static uh2 b(i18 i18Var) {
        i18Var.O(1);
        int D = i18Var.D();
        long j = i18Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = i18Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = i18Var.u();
            i18Var.O(2);
            i2++;
        }
        i18Var.O((int) (j - i18Var.b));
        return new uh2(jArr, jArr2, (byte) 29);
    }
}
