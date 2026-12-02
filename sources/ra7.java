// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
