// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg2 b;

    public /* synthetic */ v1b(gg2 gg2Var, byte b) {
        this.a = b;
        this.b = gg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gg2 gg2Var = this.b;
        switch (b) {
            case 0:
                gg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                gg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                gg2Var.a(Boolean.FALSE, null);
                break;
            default:
                ol.d3(new v1b(gg2Var, (byte) 2));
                break;
        }
    }
}
