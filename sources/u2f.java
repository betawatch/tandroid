// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class u2f {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(sd3 sd3Var, boolean z) {
        int i;
        m88 m88Var = new m88(16);
        boolean z2 = true;
        while (true) {
            m88Var.K(8);
            if (!sd3Var.d(m88Var.a, 0, 8, true)) {
                break;
            }
            long C = m88Var.C();
            int m = m88Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!sd3Var.d(m88Var.a, 8, 8, true)) {
                    break;
                }
                m88Var.M(16);
                C = m88Var.G();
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
                m88Var.K(4);
                sd3Var.d(m88Var.a, 0, 4, false);
                if (m88Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                sd3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    sd3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
