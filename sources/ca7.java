// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ca7 extends uc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ ga7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca7(ga7 ga7Var, xu xuVar, nvb nvbVar) {
        super(null, xuVar, nvbVar);
        this.Y = ga7Var;
        this.W = -1;
    }

    @Override // uc2, ee3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            ul.r(runnable);
        }
        ba7 ba7Var = new ba7(this, (byte) 0);
        this.X = ba7Var;
        ul.e3(ba7Var);
        ga7 ga7Var = this.Y;
        if (ga7Var.W) {
            ga7Var.W = false;
            ul.e3(new ba7(this, (byte) 1));
        }
    }

    @Override // uc2
    public final void V() {
        ma7 ma7Var = this.Y.d0;
        ul.r(ma7Var.E);
        ma7Var.E.run();
        if (this.W == -1) {
            this.W = yt7.f(ma7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            ul.r(runnable);
            this.X = null;
        }
    }

    @Override // uc2, ee3, ne9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            ul.r(runnable);
        }
        ba7 ba7Var = new ba7(this, (byte) 2);
        this.X = ba7Var;
        ul.e3(ba7Var);
    }
}
