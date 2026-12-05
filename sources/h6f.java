// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class h6f {
    public static void a(ph9 ph9Var, hvb hvbVar) {
        ph9Var.p(lvb.v0(lvb.Fi, hvbVar), hvbVar != null ? hvbVar.b() : lvb.I.o());
    }

    public static int b(kl0 kl0Var) {
        if (kl0Var == null) {
            return 0;
        }
        return c(kl0Var) + (Math.max(0, kl0Var.c) > 0 ? pl.M(cq1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(kl0 kl0Var) {
        if ((kl0Var == null ? 0 : kl0Var.k.size()) <= 0) {
            return 0;
        }
        return pl.M(((r1 - 1) << 4) + 12);
    }

    public static int d(kl0 kl0Var) {
        if ((kl0Var == null ? 0 : kl0Var.k.size()) <= 0) {
            return 0;
        }
        return pl.M(((r1 - 1) << 4) + 8);
    }
}
