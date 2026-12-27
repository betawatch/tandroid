// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class r5h {
    public static void a(ms9 ms9Var, krd krdVar) {
        ms9Var.p(ord.u0(ord.xi, krdVar), krdVar != null ? krdVar.a() : ord.I.o());
    }

    public static int b(jn0 jn0Var) {
        if (jn0Var == null) {
            return 0;
        }
        return c(jn0Var) + (Math.max(0, jn0Var.c) > 0 ? an.M(xr1.i(r4, 1, 24, 28)) : 0);
    }

    public static int c(jn0 jn0Var) {
        if ((jn0Var == null ? 0 : jn0Var.k.size()) <= 0) {
            return 0;
        }
        return an.M(((r1 - 1) << 4) + 12);
    }

    public static int d(jn0 jn0Var) {
        if ((jn0Var == null ? 0 : jn0Var.k.size()) <= 0) {
            return 0;
        }
        return an.M(((r1 - 1) << 4) + 8);
    }
}
