// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class haf {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(tf3 tf3Var, boolean z) {
        int i;
        jd8 jd8Var = new jd8(16);
        boolean z2 = true;
        while (true) {
            jd8Var.K(8);
            if (!tf3Var.l(jd8Var.a, 0, 8, true)) {
                break;
            }
            long C = jd8Var.C();
            int m = jd8Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!tf3Var.l(jd8Var.a, 8, 8, true)) {
                    break;
                }
                jd8Var.M(16);
                C = jd8Var.G();
                i = 16;
            }
            long j = i;
            if (C < j) {
                break;
            }
            int i2 = (int) (C - j);
            if (z2) {
                if (m != 1718909296 || i2 < 8) {
                    break;
                }
                jd8Var.K(4);
                tf3Var.l(jd8Var.a, 0, 4, false);
                if (jd8Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                tf3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    tf3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
