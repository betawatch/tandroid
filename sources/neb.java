// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class neb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e55 b;

    public /* synthetic */ neb(e55 e55Var, byte b) {
        this.a = b;
        this.b = e55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e55 e55Var = this.b;
        switch (b) {
            case 0:
                e55Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                e55Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                cn.g3(new neb(e55Var, (byte) 3));
                break;
            default:
                e55Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
