// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ox5 extends mx5 {
    public final wx5 e;
    public final px5 f;
    public final hh2 h;
    public final Object n;

    public ox5(wx5 wx5Var, px5 px5Var, hh2 hh2Var, Object obj) {
        this.e = wx5Var;
        this.f = px5Var;
        this.h = hh2Var;
        this.n = obj;
    }

    @Override // mx5
    public final boolean k() {
        return false;
    }

    @Override // mx5
    public final void l(Throwable th) {
        hh2 hh2Var = this.h;
        hh2 E = wx5.E(hh2Var);
        wx5 wx5Var = this.e;
        px5 px5Var = this.f;
        Object obj = this.n;
        if (E == null || !wx5Var.O(px5Var, E, obj)) {
            px5Var.a.c(new m96(2), 2);
            hh2 E2 = wx5.E(hh2Var);
            if (E2 == null || !wx5Var.O(px5Var, E2, obj)) {
                wx5Var.f(wx5Var.p(px5Var, obj));
            }
        }
    }
}
