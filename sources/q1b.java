// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy4 b;

    public /* synthetic */ q1b(sy4 sy4Var, byte b) {
        this.a = b;
        this.b = sy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy4 sy4Var = this.b;
        switch (b) {
            case 0:
                sy4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                sy4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                pl.e3(new q1b(sy4Var, (byte) 3));
                break;
            default:
                sy4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
