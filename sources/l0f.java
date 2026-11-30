// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class l0f {
    public static void a(id9 id9Var, kqb kqbVar) {
        id9Var.p(pqb.v0(pqb.Fi, kqbVar), kqbVar != null ? kqbVar.a() : pqb.I.o());
    }

    public static int b(mk0 mk0Var) {
        if (mk0Var == null) {
            return 0;
        }
        return c(mk0Var) + (Math.max(0, mk0Var.c) > 0 ? gl.M(dp1.h(r4, 1, 24, 28)) : 0);
    }

    public static int c(mk0 mk0Var) {
        if ((mk0Var == null ? 0 : mk0Var.k.size()) <= 0) {
            return 0;
        }
        return gl.M(((r1 - 1) << 4) + 12);
    }

    public static int d(mk0 mk0Var) {
        if ((mk0Var == null ? 0 : mk0Var.k.size()) <= 0) {
            return 0;
        }
        return gl.M(((r1 - 1) << 4) + 8);
    }
}
