// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m97 extends qc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ q97 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m97(q97 q97Var, su suVar, stb stbVar) {
        super(null, suVar, stbVar);
        this.Y = q97Var;
        this.W = -1;
    }

    @Override // qc2, zd3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
        }
        l97 l97Var = new l97(this, (byte) 0);
        this.X = l97Var;
        pl.e3(l97Var);
        q97 q97Var = this.Y;
        if (q97Var.W) {
            q97Var.W = false;
            pl.e3(new l97(this, (byte) 1));
        }
    }

    @Override // qc2
    public final void V() {
        w97 w97Var = this.Y.d0;
        pl.r(w97Var.E);
        w97Var.E.run();
        if (this.W == -1) {
            this.W = es7.f(w97Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
            this.X = null;
        }
    }

    @Override // qc2, zd3, xc9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
        }
        l97 l97Var = new l97(this, (byte) 2);
        this.X = l97Var;
        pl.e3(l97Var);
    }
}
