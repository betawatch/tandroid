// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz4 b;

    public /* synthetic */ d4b(iz4 iz4Var, byte b) {
        this.a = b;
        this.b = iz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                iz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                iz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                am.f3(new d4b(iz4Var, (byte) 3));
                break;
            default:
                iz4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
