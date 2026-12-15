// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class pze {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(yd3 yd3Var, boolean z) {
        int i;
        s68 s68Var = new s68(16);
        boolean z2 = true;
        while (true) {
            s68Var.K(8);
            if (!yd3Var.f(s68Var.a, 0, 8, true)) {
                break;
            }
            long C = s68Var.C();
            int m = s68Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!yd3Var.f(s68Var.a, 8, 8, true)) {
                    break;
                }
                s68Var.M(16);
                C = s68Var.G();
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
                s68Var.K(4);
                yd3Var.f(s68Var.a, 0, 4, false);
                if (s68Var.m() != 1751476579) {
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
