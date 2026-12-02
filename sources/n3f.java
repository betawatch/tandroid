// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
