// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class e4h {
    public static void a(nr9 nr9Var, bqd bqdVar) {
        nr9Var.p(fqd.u0(fqd.xi, bqdVar), bqdVar != null ? bqdVar.a() : fqd.I.o());
    }

    public static int b(jn0 jn0Var) {
        if (jn0Var == null) {
            return 0;
        }
        return c(jn0Var) + (Math.max(0, jn0Var.c) > 0 ? an.M(wr1.i(r4, 1, 24, 28)) : 0);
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
