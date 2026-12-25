// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class sbf {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(vg3 vg3Var, boolean z) {
        int i;
        yd8 yd8Var = new yd8(16);
        boolean z2 = true;
        while (true) {
            yd8Var.K(8);
            if (!vg3Var.h(yd8Var.a, 0, 8, true)) {
                break;
            }
            long C = yd8Var.C();
            int m = yd8Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!vg3Var.h(yd8Var.a, 8, 8, true)) {
                    break;
                }
                yd8Var.M(16);
                C = yd8Var.G();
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
                yd8Var.K(4);
                vg3Var.h(yd8Var.a, 0, 4, false);
                if (yd8Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                vg3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    vg3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
