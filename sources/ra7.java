// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ra7 extends pc2 {
    public Runnable W;

    @Override // pc2, yd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        qa7 qa7Var = new qa7(this, (byte) 0);
        this.W = qa7Var;
        ol.d3(qa7Var);
    }

    @Override // pc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        if (d21.a) {
            ve4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // pc2, yd3, xc9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
        }
        qa7 qa7Var = new qa7(this, (byte) 1);
        this.W = qa7Var;
        ol.d3(qa7Var);
    }

    @Override // yd3
    public final void F() {
    }
}
