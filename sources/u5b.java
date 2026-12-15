// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg2 b;

    public /* synthetic */ u5b(xg2 xg2Var, byte b) {
        this.a = b;
        this.b = xg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg2 xg2Var = this.b;
        switch (b) {
            case 0:
                xg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                xg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                xg2Var.a(Boolean.FALSE, null);
                break;
            default:
                bm.f3(new u5b(xg2Var, (byte) 2));
                break;
        }
    }
}
