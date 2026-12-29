// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tc7 extends rc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ wc7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc7(wc7 wc7Var, ov ovVar, ule uleVar) {
        super(null, ovVar, uleVar);
        this.Y = wc7Var;
        this.W = -1;
    }

    @Override // rc2, re3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
        }
        sc7 sc7Var = new sc7(this, (byte) 0);
        this.X = sc7Var;
        nm.h3(sc7Var);
        wc7 wc7Var = this.Y;
        if (wc7Var.c0) {
            wc7Var.c0 = false;
            nm.h3(new sc7(this, (byte) 1));
        }
    }

    @Override // rc2
    public final void W() {
        cd7 cd7Var = this.Y.g0;
        nm.r(cd7Var.H);
        cd7Var.H.run();
        if (this.W == -1) {
            this.W = ex7.f(cd7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
            this.X = null;
        }
    }

    @Override // rc2, re3, lh9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
        }
        sc7 sc7Var = new sc7(this, (byte) 2);
        this.X = sc7Var;
        nm.h3(sc7Var);
    }
}
