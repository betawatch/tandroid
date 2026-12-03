// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ave {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(bd3 bd3Var, boolean z) {
        int i;
        d38 d38Var = new d38(16);
        boolean z2 = true;
        while (true) {
            d38Var.K(8);
            if (!bd3Var.d(d38Var.a, 0, 8, true)) {
                break;
            }
            long C = d38Var.C();
            int m = d38Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!bd3Var.d(d38Var.a, 8, 8, true)) {
                    break;
                }
                d38Var.M(16);
                C = d38Var.G();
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
                d38Var.K(4);
                bd3Var.d(d38Var.a, 0, 4, false);
                if (d38Var.m() != 1751476579) {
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
