// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class rze {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(yd3 yd3Var, boolean z) {
        int i;
        t68 t68Var = new t68(16);
        boolean z2 = true;
        while (true) {
            t68Var.K(8);
            if (!yd3Var.f(t68Var.a, 0, 8, true)) {
                break;
            }
            long C = t68Var.C();
            int m = t68Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!yd3Var.f(t68Var.a, 8, 8, true)) {
                    break;
                }
                t68Var.M(16);
                C = t68Var.G();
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
                t68Var.K(4);
                yd3Var.f(t68Var.a, 0, 4, false);
                if (t68Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                yd3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    yd3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
