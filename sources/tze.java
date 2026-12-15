// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class tze {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(yd3 yd3Var, boolean z) {
        int i;
        v68 v68Var = new v68(16);
        boolean z2 = true;
        while (true) {
            v68Var.K(8);
            if (!yd3Var.f(v68Var.a, 0, 8, true)) {
                break;
            }
            long C = v68Var.C();
            int m = v68Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!yd3Var.f(v68Var.a, 8, 8, true)) {
                    break;
                }
                v68Var.M(16);
                C = v68Var.G();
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
                v68Var.K(4);
                yd3Var.f(v68Var.a, 0, 4, false);
                if (v68Var.m() != 1751476579) {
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
