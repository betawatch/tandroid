// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej2 b;

    public /* synthetic */ rfb(ej2 ej2Var, byte b) {
        this.a = b;
        this.b = ej2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej2 ej2Var = this.b;
        switch (b) {
            case 0:
                ej2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                ej2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ej2Var.a(Boolean.FALSE, null);
                break;
            default:
                cn.g3(new rfb(ej2Var, (byte) 2));
                break;
        }
    }
}
