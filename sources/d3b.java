// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az4 b;

    public /* synthetic */ d3b(az4 az4Var, byte b) {
        this.a = b;
        this.b = az4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        az4 az4Var = this.b;
        switch (b) {
            case 0:
                az4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                az4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                pl.e3(new d3b(az4Var, (byte) 3));
                break;
            default:
                az4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
