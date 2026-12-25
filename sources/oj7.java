// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oj7 extends ff2 {
    public Runnable W;

    @Override // ff2, rh3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        nj7 nj7Var = new nj7(this, (byte) 0);
        this.W = nj7Var;
        cn.g3(nj7Var);
    }

    @Override // ff2
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        if (e41.a) {
            rk4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // ff2, rh3, eo9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
        }
        nj7 nj7Var = new nj7(this, (byte) 1);
        this.W = nj7Var;
        cn.g3(nj7Var);
    }

    @Override // rh3
    public final void F() {
    }
}
