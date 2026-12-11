// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og2 b;

    public /* synthetic */ i4b(og2 og2Var, byte b) {
        this.a = b;
        this.b = og2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        og2 og2Var = this.b;
        switch (b) {
            case 0:
                og2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                og2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                og2Var.a(Boolean.FALSE, null);
                break;
            default:
                am.f3(new i4b(og2Var, (byte) 2));
                break;
        }
    }
}
