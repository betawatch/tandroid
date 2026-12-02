// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class r87 extends cc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ v87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r87(v87 v87Var, eu euVar, atb atbVar) {
        super(null, euVar, atbVar);
        this.Y = v87Var;
        this.W = -1;
    }

    @Override // cc2, fd3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        q87 q87Var = new q87(this, (byte) 0);
        this.X = q87Var;
        gl.d3(q87Var);
        v87 v87Var = this.Y;
        if (v87Var.W) {
            v87Var.W = false;
            gl.d3(new q87(this, (byte) 1));
        }
    }

    @Override // cc2
    public final void V() {
        b97 b97Var = this.Y.d0;
        gl.r(b97Var.E);
        b97Var.E.run();
        if (this.W == -1) {
            this.W = or7.f(b97Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
            this.X = null;
        }
    }

    @Override // cc2, fd3, hc9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        q87 q87Var = new q87(this, (byte) 2);
        this.X = q87Var;
        gl.d3(q87Var);
    }
}
