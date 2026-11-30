// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class j2f {
    public static void a(qe9 qe9Var, trb trbVar) {
        qe9Var.p(xrb.v0(xrb.Fi, trbVar), trbVar != null ? trbVar.a() : xrb.I.o());
    }

    public static int b(mk0 mk0Var) {
        if (mk0Var == null) {
            return 0;
        }
        return c(mk0Var) + (Math.max(0, mk0Var.c) > 0 ? hl.M(dp1.h(r4, 1, 24, 28)) : 0);
    }

    public static int c(mk0 mk0Var) {
        if ((mk0Var == null ? 0 : mk0Var.k.size()) <= 0) {
            return 0;
        }
        return hl.M(((r1 - 1) << 4) + 12);
    }

    public static int d(mk0 mk0Var) {
        if ((mk0Var == null ? 0 : mk0Var.k.size()) <= 0) {
            return 0;
        }
        return hl.M(((r1 - 1) << 4) + 8);
    }
}
