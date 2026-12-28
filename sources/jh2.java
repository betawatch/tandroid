// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jh2 extends qe3 {
    public final cp F = new cp((int[]) null);
    public final /* synthetic */ uh2 G;

    public jh2(uh2 uh2Var) {
        this.G = uh2Var;
    }

    @Override // qe3
    public final void N() {
        this.F.e();
    }

    @Override // qe3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // qe3
    public final void P(kg9 kg9Var) {
        this.G.c.invalidate();
    }

    @Override // qe3, tf9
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
