// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class g7f {
    public static void a(dj9 dj9Var, iwb iwbVar) {
        dj9Var.p(nwb.w0(nwb.Di, iwbVar), iwbVar != null ? iwbVar.b() : nwb.I.o());
    }

    public static int b(vl0 vl0Var) {
        if (vl0Var == null) {
            return 0;
        }
        return c(vl0Var) + (Math.max(0, vl0Var.c) > 0 ? bm.M(nq1.j(r4, 1, 24, 28)) : 0);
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
