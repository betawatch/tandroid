// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg2 b;

    public /* synthetic */ a6b(xg2 xg2Var, byte b) {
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
                bm.f3(new a6b(xg2Var, (byte) 2));
                break;
        }
    }
}
