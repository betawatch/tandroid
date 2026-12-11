// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class jxe {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(kd3 kd3Var, boolean z) {
        int i;
        o58 o58Var = new o58(16);
        boolean z2 = true;
        while (true) {
            o58Var.K(8);
            if (!kd3Var.d(o58Var.a, 0, 8, true)) {
                break;
            }
            long C = o58Var.C();
            int m = o58Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!kd3Var.d(o58Var.a, 8, 8, true)) {
                    break;
                }
                o58Var.M(16);
                C = o58Var.G();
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
                o58Var.K(4);
                kd3Var.d(o58Var.a, 0, 4, false);
                if (o58Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                kd3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    kd3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
