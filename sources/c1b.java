// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tf2 b;

    public /* synthetic */ c1b(tf2 tf2Var, byte b) {
        this.a = b;
        this.b = tf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tf2 tf2Var = this.b;
        switch (b) {
            case 0:
                tf2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                tf2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                tf2Var.a(Boolean.FALSE, null);
                break;
            default:
                gl.d3(new c1b(tf2Var, (byte) 2));
                break;
        }
    }
}
