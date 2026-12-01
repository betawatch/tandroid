// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class m3f {
    public static void a(tf9 tf9Var, ysb ysbVar) {
        tf9Var.p(ctb.v0(ctb.Fi, ysbVar), ysbVar != null ? ysbVar.b() : ctb.I.o());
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
