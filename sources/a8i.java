// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class a8i {
    public static void a(pf9 pf9Var, wue wueVar) {
        pf9Var.p(ave.u0(ave.xi, wueVar), wueVar != null ? wueVar.a() : ave.I.o());
    }

    public static int b(hm0 hm0Var) {
        if (hm0Var == null) {
            return 0;
        }
        return c(hm0Var) + (Math.max(0, hm0Var.c) > 0 ? pm.M(vp1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(hm0 hm0Var) {
        if ((hm0Var == null ? 0 : hm0Var.k.size()) <= 0) {
            return 0;
        }
        return pm.M(((r1 - 1) << 4) + 12);
    }

    public static int d(hm0 hm0Var) {
        if ((hm0Var == null ? 0 : hm0Var.k.size()) <= 0) {
            return 0;
        }
        return pm.M(((r1 - 1) << 4) + 8);
    }
}
