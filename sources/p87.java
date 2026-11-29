// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p87 extends fc2 {
    public Runnable W;

    @Override // fc2, hd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
            this.W = null;
        }
        o87 o87Var = new o87(this, (byte) 0);
        this.W = o87Var;
        hm.c3(o87Var);
    }

    @Override // fc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
            this.W = null;
        }
        if (f21.a) {
            fd4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // fc2, hd3, fa9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
        }
        o87 o87Var = new o87(this, (byte) 1);
        this.W = o87Var;
        hm.c3(o87Var);
    }

    @Override // hd3
    public final void F() {
    }
}
