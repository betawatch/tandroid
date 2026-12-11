// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ua7 extends xc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ ya7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua7(ya7 ya7Var, bv bvVar, ewb ewbVar) {
        super(null, bvVar, ewbVar);
        this.Y = ya7Var;
        this.W = -1;
    }

    @Override // xc2, he3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            am.r(runnable);
        }
        ta7 ta7Var = new ta7(this, (byte) 0);
        this.X = ta7Var;
        am.f3(ta7Var);
        ya7 ya7Var = this.Y;
        if (ya7Var.W) {
            ya7Var.W = false;
            am.f3(new ta7(this, (byte) 1));
        }
    }

    @Override // xc2
    public final void V() {
        eb7 eb7Var = this.Y.d0;
        am.r(eb7Var.E);
        eb7Var.E.run();
        if (this.W == -1) {
            this.W = ru7.f(eb7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            am.r(runnable);
            this.X = null;
        }
    }

    @Override // xc2, he3, if9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            am.r(runnable);
        }
        ta7 ta7Var = new ta7(this, (byte) 2);
        this.X = ta7Var;
        am.f3(ta7Var);
    }
}
