// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class de7 extends bd2 {
    public Runnable W;

    @Override // bd2, qe3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        ce7 ce7Var = new ce7(this, (byte) 0);
        this.W = ce7Var;
        bm.g3(ce7Var);
    }

    @Override // bd2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (l21.a) {
            zf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // bd2, qe3, li9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        ce7 ce7Var = new ce7(this, (byte) 1);
        this.W = ce7Var;
        bm.g3(ce7Var);
    }

    @Override // qe3
    public final void F() {
    }
}
