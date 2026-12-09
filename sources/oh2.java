// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oh2 extends je3 {
    public final po F = new po((int[]) null);
    public final /* synthetic */ ai2 G;

    public oh2(ai2 ai2Var) {
        this.G = ai2Var;
    }

    @Override // je3
    public final void N() {
        this.F.e();
    }

    @Override // je3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // je3
    public final void P(ig9 ig9Var) {
        this.G.c.invalidate();
    }

    @Override // je3, rf9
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
