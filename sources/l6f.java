// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class l6f {
    public static void a(ai9 ai9Var, nvb nvbVar) {
        ai9Var.p(svb.w0(svb.Di, nvbVar), nvbVar != null ? nvbVar.b() : svb.I.o());
    }

    public static int b(ql0 ql0Var) {
        if (ql0Var == null) {
            return 0;
        }
        return c(ql0Var) + (Math.max(0, ql0Var.c) > 0 ? ul.M(iq1.j(r4, 1, 24, 28)) : 0);
    }

    public static int c(ql0 ql0Var) {
        if ((ql0Var == null ? 0 : ql0Var.k.size()) <= 0) {
            return 0;
        }
        return ul.M(((r1 - 1) << 4) + 12);
    }

    public static int d(ql0 ql0Var) {
        if ((ql0Var == null ? 0 : ql0Var.k.size()) <= 0) {
            return 0;
        }
        return ul.M(((r1 - 1) << 4) + 8);
    }
}
