// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class aza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly4 b;

    public /* synthetic */ aza(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                ly4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                ly4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ly4Var.a(Boolean.FALSE, null);
                break;
            default:
                pm.h3(new aza(ly4Var, (byte) 2));
                break;
        }
    }
}
