// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r77 extends jb2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ v77 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r77(v77 v77Var, fu fuVar, trb trbVar) {
        super(null, fuVar, trbVar);
        this.Y = v77Var;
        this.W = -1;
    }

    @Override // jb2, lc3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            hl.r(runnable);
        }
        q77 q77Var = new q77(this, (byte) 0);
        this.X = q77Var;
        hl.d3(q77Var);
        v77 v77Var = this.Y;
        if (v77Var.W) {
            v77Var.W = false;
            hl.d3(new q77(this, (byte) 1));
        }
    }

    @Override // jb2
    public final void V() {
        b87 b87Var = this.Y.d0;
        hl.r(b87Var.E);
        b87Var.E.run();
        if (this.W == -1) {
            this.W = lq7.f(b87Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            hl.r(runnable);
            this.X = null;
        }
    }

    @Override // jb2, lc3, cb9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            hl.r(runnable);
        }
        q77 q77Var = new q77(this, (byte) 2);
        this.X = q77Var;
        hl.d3(q77Var);
    }
}
