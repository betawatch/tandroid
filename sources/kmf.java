// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class kmf {
    public static void a(ss9 ss9Var, h8c h8cVar) {
        ss9Var.p(l8c.u0(l8c.xi, h8cVar), h8cVar != null ? h8cVar.a() : l8c.I.o());
    }

    public static int b(nn0 nn0Var) {
        if (nn0Var == null) {
            return 0;
        }
        return c(nn0Var) + (Math.max(0, nn0Var.c) > 0 ? cn.M(ds1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(nn0 nn0Var) {
        if ((nn0Var == null ? 0 : nn0Var.k.size()) <= 0) {
            return 0;
        }
        return cn.M(((r1 - 1) << 4) + 12);
    }

    public static int d(nn0 nn0Var) {
        if ((nn0Var == null ? 0 : nn0Var.k.size()) <= 0) {
            return 0;
        }
        return cn.M(((r1 - 1) << 4) + 8);
    }
}
