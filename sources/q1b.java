// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
