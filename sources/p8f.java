// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class p8f {
    public static es7 a(tf3 tf3Var, boolean z, boolean z2) {
        es7 J0 = new ah3((byte) 15).J0(tf3Var, !z ? ax5.b : z2 ? ax5.c : null, 0);
        if (J0 == null || J0.a.length == 0) {
            return null;
        }
        return J0;
    }

    public static o97 b(jd8 jd8Var) {
        jd8Var.O(1);
        int D = jd8Var.D();
        long j = jd8Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = jd8Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = jd8Var.u();
            jd8Var.O(2);
            i2++;
        }
        jd8Var.O((int) (j - jd8Var.b));
        return new o97(jArr, jArr2, false);
    }
}
