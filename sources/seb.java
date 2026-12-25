// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class seb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj2 b;

    public /* synthetic */ seb(cj2 cj2Var, byte b) {
        this.a = b;
        this.b = cj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cj2 cj2Var = this.b;
        switch (b) {
            case 0:
                cj2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                cj2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                cj2Var.a(Boolean.FALSE, null);
                break;
            default:
                cn.g3(new seb(cj2Var, (byte) 2));
                break;
        }
    }
}
