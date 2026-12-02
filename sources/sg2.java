// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
