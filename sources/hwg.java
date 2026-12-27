// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class hwg {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(pg3 pg3Var, boolean z) {
        int i;
        te8 te8Var = new te8(16);
        boolean z2 = true;
        while (true) {
            te8Var.K(8);
            if (!pg3Var.e(te8Var.a, 0, 8, true)) {
                break;
            }
            long C = te8Var.C();
            int m = te8Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!pg3Var.e(te8Var.a, 8, 8, true)) {
                    break;
                }
                te8Var.M(16);
                C = te8Var.G();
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
                te8Var.K(4);
                pg3Var.e(te8Var.a, 0, 4, false);
                if (te8Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                pg3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    pg3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
