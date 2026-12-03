// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k97 extends pc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ o97 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k97(o97 o97Var, ru ruVar, rtb rtbVar) {
        super(null, ruVar, rtbVar);
        this.Y = o97Var;
        this.W = -1;
    }

    @Override // pc2, yd3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            ol.r(runnable);
        }
        j97 j97Var = new j97(this, (byte) 0);
        this.X = j97Var;
        ol.d3(j97Var);
        o97 o97Var = this.Y;
        if (o97Var.W) {
            o97Var.W = false;
            ol.d3(new j97(this, (byte) 1));
        }
    }

    @Override // pc2
    public final void V() {
        u97 u97Var = this.Y.d0;
        ol.r(u97Var.E);
        u97Var.E.run();
        if (this.W == -1) {
            this.W = ds7.f(u97Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            ol.r(runnable);
            this.X = null;
        }
    }

    @Override // pc2, yd3, wc9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            ol.r(runnable);
        }
        j97 j97Var = new j97(this, (byte) 2);
        this.X = j97Var;
        ol.d3(j97Var);
    }
}
