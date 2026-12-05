// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class qwe {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(bd3 bd3Var, boolean z) {
        int i;
        l48 l48Var = new l48(16);
        boolean z2 = true;
        while (true) {
            l48Var.K(8);
            if (!bd3Var.d(l48Var.a, 0, 8, true)) {
                break;
            }
            long C = l48Var.C();
            int m = l48Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!bd3Var.d(l48Var.a, 8, 8, true)) {
                    break;
                }
                l48Var.M(16);
                C = l48Var.G();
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
                l48Var.K(4);
                bd3Var.d(l48Var.a, 0, 4, false);
                if (l48Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                bd3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    bd3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
