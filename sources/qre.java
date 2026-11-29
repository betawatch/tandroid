// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class qre {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(kc3 kc3Var, boolean z) {
        int i;
        n08 n08Var = new n08(16);
        boolean z2 = true;
        while (true) {
            n08Var.K(8);
            if (!kc3Var.d(n08Var.a, 0, 8, true)) {
                break;
            }
            long C = n08Var.C();
            int m = n08Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!kc3Var.d(n08Var.a, 8, 8, true)) {
                    break;
                }
                n08Var.M(16);
                C = n08Var.G();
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
                n08Var.K(4);
                kc3Var.d(n08Var.a, 0, 4, false);
                if (n08Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                kc3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    kc3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
