// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class clf {
    public static void a(sr9 sr9Var, z6c z6cVar) {
        sr9Var.p(d7c.u0(d7c.xi, z6cVar), z6cVar != null ? z6cVar.a() : d7c.I.o());
    }

    public static int b(mn0 mn0Var) {
        if (mn0Var == null) {
            return 0;
        }
        return c(mn0Var) + (Math.max(0, mn0Var.c) > 0 ? cn.M(bs1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(mn0 mn0Var) {
        if ((mn0Var == null ? 0 : mn0Var.k.size()) <= 0) {
            return 0;
        }
        return cn.M(((r1 - 1) << 4) + 12);
    }

    public static int d(mn0 mn0Var) {
        if ((mn0Var == null ? 0 : mn0Var.k.size()) <= 0) {
            return 0;
        }
        return cn.M(((r1 - 1) << 4) + 8);
    }
}
