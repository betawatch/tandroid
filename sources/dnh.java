// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dnh {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(sd3 sd3Var, boolean z) {
        int i;
        z68 z68Var = new z68(16);
        boolean z2 = true;
        while (true) {
            z68Var.K(8);
            if (!sd3Var.i(z68Var.a, 0, 8, true)) {
                break;
            }
            long C = z68Var.C();
            int m = z68Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!sd3Var.i(z68Var.a, 8, 8, true)) {
                    break;
                }
                z68Var.M(16);
                C = z68Var.G();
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
                z68Var.K(4);
                sd3Var.i(z68Var.a, 0, 4, false);
                if (z68Var.m() != 1751476579) {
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
