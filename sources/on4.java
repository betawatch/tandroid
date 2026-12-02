// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
