// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ucf {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(xg3 xg3Var, boolean z) {
        int i;
        ye8 ye8Var = new ye8(16);
        boolean z2 = true;
        while (true) {
            ye8Var.K(8);
            if (!xg3Var.h(ye8Var.a, 0, 8, true)) {
                break;
            }
            long C = ye8Var.C();
            int m = ye8Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!xg3Var.h(ye8Var.a, 8, 8, true)) {
                    break;
                }
                ye8Var.M(16);
                C = ye8Var.G();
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
                ye8Var.K(4);
                xg3Var.h(ye8Var.a, 0, 4, false);
                if (ye8Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                xg3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    xg3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
