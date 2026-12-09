// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rxe {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(md3 md3Var, boolean z) {
        int i;
        z58 z58Var = new z58(16);
        boolean z2 = true;
        while (true) {
            z58Var.K(8);
            if (!md3Var.d(z58Var.a, 0, 8, true)) {
                break;
            }
            long C = z58Var.C();
            int m = z58Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!md3Var.d(z58Var.a, 8, 8, true)) {
                    break;
                }
                z58Var.M(16);
                C = z58Var.G();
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
                z58Var.K(4);
                md3Var.d(z58Var.a, 0, 4, false);
                if (z58Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                md3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    md3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
