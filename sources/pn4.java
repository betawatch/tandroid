// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class pn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn4 b;

    public /* synthetic */ pn4(xn4 xn4Var, byte b) {
        this.a = b;
        this.b = xn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xn4 xn4Var = this.b;
        switch (b) {
            case 0:
                xn4Var.t();
                if (xn4Var.b.g()) {
                    gl.e3(this, 500L);
                    break;
                }
                break;
            default:
                if (!xn4Var.b.D()) {
                    xn4Var.x = false;
                    xn4Var.q(false);
                    xn4Var.z = false;
                    break;
                } else {
                    gl.e3(this, 1500L);
                    break;
                }
        }
    }
}
