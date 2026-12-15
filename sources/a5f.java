// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class a5f {
    public static wo8 a(wo8 wo8Var, wo8 wo8Var2) {
        if (wo8Var != null) {
            io4 io4Var = wo8Var.a;
            if (wo8Var2 != null) {
                vo8 vo8Var = new vo8();
                for (int i = 0; i < io4Var.a.size(); i++) {
                    if (wo8Var2.a(io4Var.a(i))) {
                        vo8Var.a.b(io4Var.a(i));
                    }
                }
                return vo8Var.b();
            }
        }
        return wo8.b;
    }

    public static void b(ap8 ap8Var, e37 e37Var) {
        int i = e37Var.b;
        long j = e37Var.c;
        bv5 bv5Var = e37Var.a;
        if (i == -1) {
            if (ap8Var.m0(20)) {
                ap8Var.N0(bv5Var);
                return;
            } else {
                if (bv5Var.isEmpty()) {
                    return;
                }
                ap8Var.D0((nz6) bv5Var.get(0));
                return;
            }
        }
        if (ap8Var.m0(20)) {
            ap8Var.T(bv5Var, e37Var.b, j);
        } else {
            if (bv5Var.isEmpty()) {
                return;
            }
            ap8Var.r((nz6) bv5Var.get(0), j);
        }
    }
}
