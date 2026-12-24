// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg2 b;

    public /* synthetic */ u7b(xg2 xg2Var, byte b) {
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
                bm.g3(new u7b(xg2Var, (byte) 2));
                break;
        }
    }
}
