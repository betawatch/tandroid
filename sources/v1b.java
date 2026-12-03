// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg2 b;

    public /* synthetic */ v1b(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                hg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                hg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                hg2Var.a(Boolean.FALSE, null);
                break;
            default:
                pl.e3(new v1b(hg2Var, (byte) 2));
                break;
        }
    }
}
