// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p67 extends ib2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ t67 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p67(t67 t67Var, fu fuVar, kqb kqbVar) {
        super(null, fuVar, kqbVar);
        this.Y = t67Var;
        this.W = -1;
    }

    @Override // ib2, ic3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        o67 o67Var = new o67(this, (byte) 0);
        this.X = o67Var;
        gl.d3(o67Var);
        t67 t67Var = this.Y;
        if (t67Var.W) {
            t67Var.W = false;
            gl.d3(new o67(this, (byte) 1));
        }
    }

    @Override // ib2
    public final void V() {
        z67 z67Var = this.Y.d0;
        gl.r(z67Var.E);
        z67Var.E.run();
        if (this.W == -1) {
            this.W = ep7.f(z67Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
            this.X = null;
        }
    }

    @Override // ib2, ic3, w99
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        o67 o67Var = new o67(this, (byte) 2);
        this.X = o67Var;
        gl.d3(o67Var);
    }
}
