// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g55 b;

    public /* synthetic */ mfb(g55 g55Var, byte b) {
        this.a = b;
        this.b = g55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g55 g55Var = this.b;
        switch (b) {
            case 0:
                g55Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                g55Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                cn.g3(new mfb(g55Var, (byte) 3));
                break;
            default:
                g55Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
