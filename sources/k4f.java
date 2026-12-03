// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class k4f {
    public static void a(kg9 kg9Var, stb stbVar) {
        kg9Var.p(wtb.v0(wtb.Fi, stbVar), stbVar != null ? stbVar.b() : wtb.I.o());
    }

    public static int b(kl0 kl0Var) {
        if (kl0Var == null) {
            return 0;
        }
        return c(kl0Var) + (Math.max(0, kl0Var.c) > 0 ? pl.M(dq1.i(r4, 1, 24, 28)) : 0);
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
