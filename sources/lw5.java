// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lw5 extends jw5 {
    public final tw5 e;
    public final mw5 f;
    public final gh2 h;
    public final Object n;

    public lw5(tw5 tw5Var, mw5 mw5Var, gh2 gh2Var, Object obj) {
        this.e = tw5Var;
        this.f = mw5Var;
        this.h = gh2Var;
        this.n = obj;
    }

    @Override // jw5
    public final boolean k() {
        return false;
    }

    @Override // jw5
    public final void l(Throwable th) {
        gh2 gh2Var = this.h;
        gh2 E = tw5.E(gh2Var);
        tw5 tw5Var = this.e;
        mw5 mw5Var = this.f;
        Object obj = this.n;
        if (E == null || !tw5Var.O(mw5Var, E, obj)) {
            mw5Var.a.c(new j86(2), 2);
            gh2 E2 = tw5.E(gh2Var);
            if (E2 == null || !tw5Var.O(mw5Var, E2, obj)) {
                tw5Var.f(tw5Var.p(mw5Var, obj));
            }
        }
    }
}
