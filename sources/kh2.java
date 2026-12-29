// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kh2 extends re3 {
    public final cp F = new cp((int[]) null);
    public final /* synthetic */ vh2 G;

    public kh2(vh2 vh2Var) {
        this.G = vh2Var;
    }

    @Override // re3
    public final void N() {
        this.F.e();
    }

    @Override // re3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // re3
    public final void P(ci9 ci9Var) {
        this.G.c.invalidate();
    }

    @Override // re3, lh9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            this.F.d();
        }
        super.m();
    }
}
