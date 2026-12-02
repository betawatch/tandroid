// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry4 b;

    public /* synthetic */ q1b(ry4 ry4Var, byte b) {
        this.a = b;
        this.b = ry4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ry4 ry4Var = this.b;
        switch (b) {
            case 0:
                ry4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                ry4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ol.d3(new q1b(ry4Var, (byte) 3));
                break;
            default:
                ry4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
