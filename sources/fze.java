// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class fze {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(yd3 yd3Var, boolean z) {
        int i;
        p68 p68Var = new p68(16);
        boolean z2 = true;
        while (true) {
            p68Var.K(8);
            if (!yd3Var.f(p68Var.a, 0, 8, true)) {
                break;
            }
            long C = p68Var.C();
            int m = p68Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!yd3Var.f(p68Var.a, 8, 8, true)) {
                    break;
                }
                p68Var.M(16);
                C = p68Var.G();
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
                p68Var.K(4);
                yd3Var.f(p68Var.a, 0, 4, false);
                if (p68Var.m() != 1751476579) {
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
