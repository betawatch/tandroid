// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fh2 extends yd3 {
    public final bo F = new bo((int[]) null);
    public final /* synthetic */ rh2 G;

    public fh2(rh2 rh2Var) {
        this.G = rh2Var;
    }

    @Override // yd3
    public final void N() {
        this.F.e();
    }

    @Override // yd3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // yd3
    public final void P(pd9 pd9Var) {
        this.G.c.invalidate();
    }

    @Override // yd3, xc9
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
