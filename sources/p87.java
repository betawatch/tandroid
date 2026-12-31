// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p87 extends jb2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ s87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p87(s87 s87Var, pv pvVar, wue wueVar) {
        super(null, pvVar, wueVar);
        this.Y = s87Var;
        this.W = -1;
    }

    @Override // jb2, ad3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            pm.r(runnable);
        }
        o87 o87Var = new o87(this, (byte) 0);
        this.X = o87Var;
        pm.h3(o87Var);
        s87 s87Var = this.Y;
        if (s87Var.c0) {
            s87Var.c0 = false;
            pm.h3(new o87(this, (byte) 1));
        }
    }

    @Override // jb2
    public final void W() {
        y87 y87Var = this.Y.g0;
        pm.r(y87Var.H);
        y87Var.H.run();
        if (this.W == -1) {
            this.W = ws7.f(y87Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            pm.r(runnable);
            this.X = null;
        }
    }

    @Override // jb2, ad3, ac9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            pm.r(runnable);
        }
        o87 o87Var = new o87(this, (byte) 2);
        this.X = o87Var;
        pm.h3(o87Var);
    }
}
