// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l97 extends pc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ p97 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l97(p97 p97Var, ru ruVar, stb stbVar) {
        super(null, ruVar, stbVar);
        this.Y = p97Var;
        this.W = -1;
    }

    @Override // pc2, yd3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            ol.r(runnable);
        }
        k97 k97Var = new k97(this, (byte) 0);
        this.X = k97Var;
        ol.d3(k97Var);
        p97 p97Var = this.Y;
        if (p97Var.W) {
            p97Var.W = false;
            ol.d3(new k97(this, (byte) 1));
        }
    }

    @Override // pc2
    public final void V() {
        v97 v97Var = this.Y.d0;
        ol.r(v97Var.E);
        v97Var.E.run();
        if (this.W == -1) {
            this.W = es7.f(v97Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            ol.r(runnable);
            this.X = null;
        }
    }

    @Override // pc2, yd3, xc9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            ol.r(runnable);
        }
        k97 k97Var = new k97(this, (byte) 2);
        this.X = k97Var;
        ol.d3(k97Var);
    }
}
