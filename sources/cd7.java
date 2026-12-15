// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cd7 extends cd2 {
    public Runnable W;

    @Override // cd2, ve3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        bd7 bd7Var = new bd7(this, (byte) 0);
        this.W = bd7Var;
        bm.f3(bd7Var);
    }

    @Override // cd2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            cg4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // cd2, ve3, qg9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        bd7 bd7Var = new bd7(this, (byte) 1);
        this.W = bd7Var;
        bm.f3(bd7Var);
    }

    @Override // ve3
    public final void F() {
    }
}
