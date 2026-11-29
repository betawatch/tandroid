// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j77 extends fc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ n77 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j77(n77 n77Var, fv fvVar, wqb wqbVar) {
        super(null, fvVar, wqbVar);
        this.Y = n77Var;
        this.W = -1;
    }

    @Override // fc2, hd3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            hm.r(runnable);
        }
        i77 i77Var = new i77(this, (byte) 0);
        this.X = i77Var;
        hm.c3(i77Var);
        n77 n77Var = this.Y;
        if (n77Var.W) {
            n77Var.W = false;
            hm.c3(new i77(this, (byte) 1));
        }
    }

    @Override // fc2
    public final void V() {
        t77 t77Var = this.Y.d0;
        hm.r(t77Var.E);
        t77Var.E.run();
        if (this.W == -1) {
            this.W = op7.f(t77Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            hm.r(runnable);
            this.X = null;
        }
    }

    @Override // fc2, hd3, fa9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            hm.r(runnable);
        }
        i77 i77Var = new i77(this, (byte) 2);
        this.X = i77Var;
        hm.c3(i77Var);
    }
}
