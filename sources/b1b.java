// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tf2 b;

    public /* synthetic */ b1b(tf2 tf2Var, byte b) {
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
                gl.d3(new b1b(tf2Var, (byte) 2));
                break;
        }
    }
}
