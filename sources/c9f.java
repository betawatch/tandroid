// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class c9f {
    public static void a(zj9 zj9Var, yxb yxbVar) {
        zj9Var.p(cyb.u0(cyb.xi, yxbVar), yxbVar != null ? yxbVar.a() : cyb.I.o());
    }

    public static int b(wl0 wl0Var) {
        if (wl0Var == null) {
            return 0;
        }
        return c(wl0Var) + (Math.max(0, wl0Var.c) > 0 ? bm.M(ds1.l(r4, 1, 24, 28)) : 0);
    }

    public static int c(wl0 wl0Var) {
        if ((wl0Var == null ? 0 : wl0Var.k.size()) <= 0) {
            return 0;
        }
        return bm.M(((r1 - 1) << 4) + 12);
    }

    public static int d(wl0 wl0Var) {
        if ((wl0Var == null ? 0 : wl0Var.k.size()) <= 0) {
            return 0;
        }
        return bm.M(((r1 - 1) << 4) + 8);
    }
}
