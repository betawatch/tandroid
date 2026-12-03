// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy4 b;

    public /* synthetic */ p1b(qy4 qy4Var, byte b) {
        this.a = b;
        this.b = qy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy4 qy4Var = this.b;
        switch (b) {
            case 0:
                qy4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                qy4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ol.d3(new p1b(qy4Var, (byte) 3));
                break;
            default:
                qy4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
