// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class k4f {
    public static void a(jg9 jg9Var, rtb rtbVar) {
        jg9Var.p(wtb.v0(wtb.Fi, rtbVar), rtbVar != null ? rtbVar.b() : wtb.I.o());
    }

    public static int b(jl0 jl0Var) {
        if (jl0Var == null) {
            return 0;
        }
        return c(jl0Var) + (Math.max(0, jl0Var.c) > 0 ? ol.M(cq1.h(r4, 1, 24, 28)) : 0);
    }

    public static int c(jl0 jl0Var) {
        if ((jl0Var == null ? 0 : jl0Var.k.size()) <= 0) {
            return 0;
        }
        return ol.M(((r1 - 1) << 4) + 12);
    }

    public static int d(jl0 jl0Var) {
        if ((jl0Var == null ? 0 : jl0Var.k.size()) <= 0) {
            return 0;
        }
        return ol.M(((r1 - 1) << 4) + 8);
    }
}
