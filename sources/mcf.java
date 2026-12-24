// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class mcf {
    public static void a(yl9 yl9Var, k0c k0cVar) {
        yl9Var.p(p0c.u0(p0c.xi, k0cVar), k0cVar != null ? k0cVar.a() : p0c.I.o());
    }

    public static int b(vl0 vl0Var) {
        if (vl0Var == null) {
            return 0;
        }
        return c(vl0Var) + (Math.max(0, vl0Var.c) > 0 ? bm.M(xr1.l(r4, 1, 24, 28)) : 0);
    }

    public static int c(vl0 vl0Var) {
        if ((vl0Var == null ? 0 : vl0Var.k.size()) <= 0) {
            return 0;
        }
        return bm.M(((r1 - 1) << 4) + 12);
    }

    public static int d(vl0 vl0Var) {
        if ((vl0Var == null ? 0 : vl0Var.k.size()) <= 0) {
            return 0;
        }
        return bm.M(((r1 - 1) << 4) + 8);
    }
}
