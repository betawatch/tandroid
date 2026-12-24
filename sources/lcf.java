// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class lcf {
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
