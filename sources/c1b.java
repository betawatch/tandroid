// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
