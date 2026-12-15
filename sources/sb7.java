// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sb7 extends cd2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ wb7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb7(wb7 wb7Var, cv cvVar, yxb yxbVar) {
        super(null, cvVar, yxbVar);
        this.Y = wb7Var;
        this.W = -1;
    }

    @Override // cd2, ve3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        rb7 rb7Var = new rb7(this, (byte) 0);
        this.X = rb7Var;
        bm.f3(rb7Var);
        wb7 wb7Var = this.Y;
        if (wb7Var.W) {
            wb7Var.W = false;
            bm.f3(new rb7(this, (byte) 1));
        }
    }

    @Override // cd2
    public final void V() {
        cc7 cc7Var = this.Y.d0;
        bm.r(cc7Var.E);
        cc7Var.E.run();
        if (this.W == -1) {
            this.W = rv7.f(cc7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
            this.X = null;
        }
    }

    @Override // cd2, ve3, ng9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        rb7 rb7Var = new rb7(this, (byte) 2);
        this.X = rb7Var;
        bm.f3(rb7Var);
    }
}
