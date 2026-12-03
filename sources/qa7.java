// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qa7 extends pc2 {
    public Runnable W;

    @Override // pc2, yd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        pa7 pa7Var = new pa7(this, (byte) 0);
        this.W = pa7Var;
        ol.d3(pa7Var);
    }

    @Override // pc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        if (d21.a) {
            ue4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // pc2, yd3, wc9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
        }
        pa7 pa7Var = new pa7(this, (byte) 1);
        this.W = pa7Var;
        ol.d3(pa7Var);
    }

    @Override // yd3
    public final void F() {
    }
}
