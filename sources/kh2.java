// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kh2 extends ee3 {
    public final io F = new io((int[]) null);
    public final /* synthetic */ wh2 G;

    public kh2(wh2 wh2Var) {
        this.G = wh2Var;
    }

    @Override // ee3
    public final void N() {
        this.F.e();
    }

    @Override // ee3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // ee3
    public final void P(ef9 ef9Var) {
        this.G.c.invalidate();
    }

    @Override // ee3, ne9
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
