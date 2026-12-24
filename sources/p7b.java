// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f05 b;

    public /* synthetic */ p7b(f05 f05Var, byte b) {
        this.a = b;
        this.b = f05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f05 f05Var = this.b;
        switch (b) {
            case 0:
                f05Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                f05Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                bm.g3(new p7b(f05Var, (byte) 3));
                break;
            default:
                f05Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
