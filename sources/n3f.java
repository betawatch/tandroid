// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class n3f {
    public static void a(uf9 uf9Var, atb atbVar) {
        uf9Var.p(etb.v0(etb.Fi, atbVar), atbVar != null ? atbVar.b() : etb.I.o());
    }

    public static int b(xk0 xk0Var) {
        if (xk0Var == null) {
            return 0;
        }
        return c(xk0Var) + (Math.max(0, xk0Var.c) > 0 ? gl.M(pp1.h(r4, 1, 24, 28)) : 0);
    }

    public static int c(xk0 xk0Var) {
        if ((xk0Var == null ? 0 : xk0Var.k.size()) <= 0) {
            return 0;
        }
        return gl.M(((r1 - 1) << 4) + 12);
    }

    public static int d(xk0 xk0Var) {
        if ((xk0Var == null ? 0 : xk0Var.k.size()) <= 0) {
            return 0;
        }
        return gl.M(((r1 - 1) << 4) + 8);
    }
}
