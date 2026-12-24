// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ek2 extends th3 {
    public final rp F = new rp((int[]) null);
    public final /* synthetic */ qk2 G;

    public ek2(qk2 qk2Var) {
        this.G = qk2Var;
    }

    @Override // th3
    public final void N() {
        this.F.e();
    }

    @Override // th3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // th3
    public final void P(vp9 vp9Var) {
        this.G.c.invalidate();
    }

    @Override // th3, ep9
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
