// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz4 b;

    public /* synthetic */ h4b(kz4 kz4Var, byte b) {
        this.a = b;
        this.b = kz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz4 kz4Var = this.b;
        switch (b) {
            case 0:
                kz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                kz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                bm.f3(new h4b(kz4Var, (byte) 3));
                break;
            default:
                kz4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
