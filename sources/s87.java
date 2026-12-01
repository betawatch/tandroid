// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s87 extends cc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ w87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s87(w87 w87Var, eu euVar, ysb ysbVar) {
        super(null, euVar, ysbVar);
        this.Y = w87Var;
        this.W = -1;
    }

    @Override // cc2, fd3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        r87 r87Var = new r87(this, (byte) 0);
        this.X = r87Var;
        gl.d3(r87Var);
        w87 w87Var = this.Y;
        if (w87Var.W) {
            w87Var.W = false;
            gl.d3(new r87(this, (byte) 1));
        }
    }

    @Override // cc2
    public final void V() {
        c97 c97Var = this.Y.d0;
        gl.r(c97Var.E);
        c97Var.E.run();
        if (this.W == -1) {
            this.W = nr7.f(c97Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
            this.X = null;
        }
    }

    @Override // cc2, fd3, gc9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        r87 r87Var = new r87(this, (byte) 2);
        this.X = r87Var;
        gl.d3(r87Var);
    }
}
