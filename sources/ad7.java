// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ad7 extends cd2 {
    public Runnable W;

    @Override // cd2, ve3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        zc7 zc7Var = new zc7(this, (byte) 0);
        this.W = zc7Var;
        bm.f3(zc7Var);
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

    @Override // cd2, ve3, og9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        zc7 zc7Var = new zc7(this, (byte) 1);
        this.W = zc7Var;
        bm.f3(zc7Var);
    }

    @Override // ve3
    public final void F() {
    }
}
