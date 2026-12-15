// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz4 b;

    public /* synthetic */ s5b(yz4 yz4Var, byte b) {
        this.a = b;
        this.b = yz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yz4 yz4Var = this.b;
        switch (b) {
            case 0:
                yz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                yz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                bm.f3(new s5b(yz4Var, (byte) 3));
                break;
            default:
                yz4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
