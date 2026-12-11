// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nh2 extends he3 {
    public final po F = new po((int[]) null);
    public final /* synthetic */ zh2 G;

    public nh2(zh2 zh2Var) {
        this.G = zh2Var;
    }

    @Override // he3
    public final void N() {
        this.F.e();
    }

    @Override // he3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // he3
    public final void P(zf9 zf9Var) {
        this.G.c.invalidate();
    }

    @Override // he3, if9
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
