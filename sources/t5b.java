// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz4 b;

    public /* synthetic */ t5b(zz4 zz4Var, byte b) {
        this.a = b;
        this.b = zz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zz4 zz4Var = this.b;
        switch (b) {
            case 0:
                zz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                zz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                bm.f3(new t5b(zz4Var, (byte) 3));
                break;
            default:
                zz4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
