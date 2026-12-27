// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uj2 extends kh3 {
    public final pp F = new pp((int[]) null);
    public final /* synthetic */ gk2 G;

    public uj2(gk2 gk2Var) {
        this.G = gk2Var;
    }

    @Override // kh3
    public final void N() {
        this.F.e();
    }

    @Override // kh3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // kh3
    public final void P(qo9 qo9Var) {
        this.G.c.invalidate();
    }

    @Override // kh3, zn9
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
