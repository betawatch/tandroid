// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class s8f {
    public static void a(wj9 wj9Var, rxb rxbVar) {
        wj9Var.p(vxb.u0(vxb.xi, rxbVar), rxbVar != null ? rxbVar.a() : vxb.I.o());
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
