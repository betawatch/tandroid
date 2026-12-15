// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class g9f {
    public static void a(ck9 ck9Var, cyb cybVar) {
        ck9Var.p(gyb.u0(gyb.xi, cybVar), cybVar != null ? cybVar.a() : gyb.I.o());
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
