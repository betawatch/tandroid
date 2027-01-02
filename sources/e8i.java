// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class e8i {
    public static void a(wb9 wb9Var, ave aveVar) {
        wb9Var.p(eve.u0(eve.xi, aveVar), aveVar != null ? aveVar.a() : eve.I.o());
    }

    public static int b(em0 em0Var) {
        if (em0Var == null) {
            return 0;
        }
        return c(em0Var) + (Math.max(0, em0Var.c) > 0 ? pm.M(op1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(em0 em0Var) {
        if ((em0Var == null ? 0 : em0Var.k.size()) <= 0) {
            return 0;
        }
        return pm.M(((r1 - 1) << 4) + 12);
    }

    public static int d(em0 em0Var) {
        if ((em0Var == null ? 0 : em0Var.k.size()) <= 0) {
            return 0;
        }
        return pm.M(((r1 - 1) << 4) + 8);
    }
}
