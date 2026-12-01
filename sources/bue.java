// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class bue {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(ic3 ic3Var, boolean z) {
        int i;
        m28 m28Var = new m28(16);
        boolean z2 = true;
        while (true) {
            m28Var.K(8);
            if (!ic3Var.d(m28Var.a, 0, 8, true)) {
                break;
            }
            long C = m28Var.C();
            int m = m28Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!ic3Var.d(m28Var.a, 8, 8, true)) {
                    break;
                }
                m28Var.M(16);
                C = m28Var.G();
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
                m28Var.K(4);
                ic3Var.d(m28Var.a, 0, 4, false);
                if (m28Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                ic3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    ic3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
