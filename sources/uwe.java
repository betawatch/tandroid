// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class uwe {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(hd3 hd3Var, boolean z) {
        int i;
        r48 r48Var = new r48(16);
        boolean z2 = true;
        while (true) {
            r48Var.K(8);
            if (!hd3Var.d(r48Var.a, 0, 8, true)) {
                break;
            }
            long C = r48Var.C();
            int m = r48Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!hd3Var.d(r48Var.a, 8, 8, true)) {
                    break;
                }
                r48Var.M(16);
                C = r48Var.G();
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
                r48Var.K(4);
                hd3Var.d(r48Var.a, 0, 4, false);
                if (r48Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                hd3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    hd3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
