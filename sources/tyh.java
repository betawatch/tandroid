// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class tyh {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(ab3 ab3Var, boolean z) {
        int i;
        r18 r18Var = new r18(16);
        boolean z2 = true;
        while (true) {
            r18Var.K(8);
            if (!ab3Var.j(r18Var.a, 0, 8, true)) {
                break;
            }
            long C = r18Var.C();
            int m = r18Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!ab3Var.j(r18Var.a, 8, 8, true)) {
                    break;
                }
                r18Var.M(16);
                C = r18Var.G();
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
                r18Var.K(4);
                ab3Var.j(r18Var.a, 0, 4, false);
                if (r18Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                ab3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    ab3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
