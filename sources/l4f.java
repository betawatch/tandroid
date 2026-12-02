// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class l4f {
    public static void a(kg9 kg9Var, stb stbVar) {
        kg9Var.p(xtb.v0(xtb.Fi, stbVar), stbVar != null ? stbVar.b() : xtb.I.o());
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
