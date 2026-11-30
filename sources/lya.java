// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw4 b;

    public /* synthetic */ lya(fw4 fw4Var, byte b) {
        this.a = b;
        this.b = fw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fw4 fw4Var = this.b;
        switch (b) {
            case 0:
                fw4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                fw4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                gl.d3(new lya(fw4Var, (byte) 3));
                break;
            default:
                fw4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
