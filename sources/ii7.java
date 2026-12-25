// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ii7 extends ff2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ mi7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii7(mi7 mi7Var, ew ewVar, z6c z6cVar) {
        super(null, ewVar, z6cVar);
        this.Y = mi7Var;
        this.W = -1;
    }

    @Override // ff2, rh3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        hi7 hi7Var = new hi7(this, (byte) 0);
        this.X = hi7Var;
        cn.g3(hi7Var);
        mi7 mi7Var = this.Y;
        if (mi7Var.c0) {
            mi7Var.c0 = false;
            cn.g3(new hi7(this, (byte) 1));
        }
    }

    @Override // ff2
    public final void W() {
        si7 si7Var = this.Y.g0;
        cn.r(si7Var.H);
        si7Var.H.run();
        if (this.W == -1) {
            this.W = v28.f(si7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
            this.X = null;
        }
    }

    @Override // ff2, rh3, eo9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        hi7 hi7Var = new hi7(this, (byte) 2);
        this.X = hi7Var;
        cn.g3(hi7Var);
    }
}
