// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cf2 extends wb3 {
    public final ep F = new ep((int[]) null);
    public final /* synthetic */ nf2 G;

    public cf2(nf2 nf2Var) {
        this.G = nf2Var;
    }

    @Override // wb3
    public final void N() {
        this.F.e();
    }

    @Override // wb3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // wb3
    public final void P(z89 z89Var) {
        this.G.c.invalidate();
    }

    @Override // wb3, i89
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
