// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg2 b;

    public /* synthetic */ m4b(pg2 pg2Var, byte b) {
        this.a = b;
        this.b = pg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pg2 pg2Var = this.b;
        switch (b) {
            case 0:
                pg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                pg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                pg2Var.a(Boolean.FALSE, null);
                break;
            default:
                bm.f3(new m4b(pg2Var, (byte) 2));
                break;
        }
    }
}
