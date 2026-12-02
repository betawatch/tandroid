// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class cue {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(ic3 ic3Var, boolean z) {
        int i;
        n28 n28Var = new n28(16);
        boolean z2 = true;
        while (true) {
            n28Var.K(8);
            if (!ic3Var.d(n28Var.a, 0, 8, true)) {
                break;
            }
            long C = n28Var.C();
            int m = n28Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!ic3Var.d(n28Var.a, 8, 8, true)) {
                    break;
                }
                n28Var.M(16);
                C = n28Var.G();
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
                n28Var.K(4);
                ic3Var.d(n28Var.a, 0, 4, false);
                if (n28Var.m() != 1751476579) {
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
