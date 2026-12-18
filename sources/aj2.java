// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class aj2 extends pg3 {
    public final ro F = new ro((int[]) null);
    public final /* synthetic */ mj2 G;

    public aj2(mj2 mj2Var) {
        this.G = mj2Var;
    }

    @Override // pg3
    public final void N() {
        this.F.e();
    }

    @Override // pg3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // pg3
    public final void P(co9 co9Var) {
        this.G.c.invalidate();
    }

    @Override // pg3, ln9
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
