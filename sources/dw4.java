// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw4 b;

    public /* synthetic */ dw4(gw4 gw4Var, byte b) {
        this.a = b;
        this.b = gw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw4 gw4Var = this.b;
        switch (b) {
            case 0:
                gw4Var.dismiss();
                break;
            default:
                gw4Var.z0();
                break;
        }
    }
}
