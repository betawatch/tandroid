// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz4 b;

    public /* synthetic */ p5b(wz4 wz4Var, byte b) {
        this.a = b;
        this.b = wz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wz4 wz4Var = this.b;
        switch (b) {
            case 0:
                wz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                wz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                bm.f3(new p5b(wz4Var, (byte) 3));
                break;
            default:
                wz4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
