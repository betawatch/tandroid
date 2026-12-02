// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sg2 extends fd3 {
    public final on F = new on((int[]) null);
    public final /* synthetic */ eh2 G;

    public sg2(eh2 eh2Var) {
        this.G = eh2Var;
    }

    @Override // fd3
    public final void N() {
        this.F.e();
    }

    @Override // fd3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // fd3
    public final void P(zc9 zc9Var) {
        this.G.c.invalidate();
    }

    @Override // fd3, hc9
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
