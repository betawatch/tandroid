// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class on4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn4 b;

    public /* synthetic */ on4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                wn4Var.t();
                if (wn4Var.b.g()) {
                    gl.e3(this, 500L);
                    break;
                }
                break;
            default:
                if (!wn4Var.b.D()) {
                    wn4Var.x = false;
                    wn4Var.q(false);
                    wn4Var.z = false;
                    break;
                } else {
                    gl.e3(this, 1500L);
                    break;
                }
        }
    }
}
