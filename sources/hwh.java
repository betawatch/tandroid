// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class hwh {
    public static void a(ij9 ij9Var, wie wieVar) {
        ij9Var.p(aje.u0(aje.xi, wieVar), wieVar != null ? wieVar.a() : aje.I.o());
    }

    public static int b(nm0 nm0Var) {
        if (nm0Var == null) {
            return 0;
        }
        return c(nm0Var) + (Math.max(0, nm0Var.c) > 0 ? nm.M(mq1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(nm0 nm0Var) {
        if ((nm0Var == null ? 0 : nm0Var.k.size()) <= 0) {
            return 0;
        }
        return nm.M(((r1 - 1) << 4) + 12);
    }

    public static int d(nm0 nm0Var) {
        if ((nm0Var == null ? 0 : nm0Var.k.size()) <= 0) {
            return 0;
        }
        return nm.M(((r1 - 1) << 4) + 8);
    }
}
