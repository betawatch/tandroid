// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gh2 extends zd3 {
    public final co F = new co((int[]) null);
    public final /* synthetic */ sh2 G;

    public gh2(sh2 sh2Var) {
        this.G = sh2Var;
    }

    @Override // zd3
    public final void N() {
        this.F.e();
    }

    @Override // zd3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // zd3
    public final void P(pd9 pd9Var) {
        this.G.c.invalidate();
    }

    @Override // zd3, xc9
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
