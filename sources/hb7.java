// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hb7 extends zc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ lb7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb7(lb7 lb7Var, cv cvVar, iwb iwbVar) {
        super(null, cvVar, iwbVar);
        this.Y = lb7Var;
        this.W = -1;
    }

    @Override // zc2, je3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        gb7 gb7Var = new gb7(this, (byte) 0);
        this.X = gb7Var;
        bm.f3(gb7Var);
        lb7 lb7Var = this.Y;
        if (lb7Var.W) {
            lb7Var.W = false;
            bm.f3(new gb7(this, (byte) 1));
        }
    }

    @Override // zc2
    public final void V() {
        rb7 rb7Var = this.Y.d0;
        bm.r(rb7Var.E);
        rb7Var.E.run();
        if (this.W == -1) {
            this.W = dv7.f(rb7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
            this.X = null;
        }
    }

    @Override // zc2, je3, rf9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        gb7 gb7Var = new gb7(this, (byte) 2);
        this.X = gb7Var;
        bm.f3(gb7Var);
    }
}
