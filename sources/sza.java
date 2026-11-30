// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax4 b;

    public /* synthetic */ sza(ax4 ax4Var, byte b) {
        this.a = b;
        this.b = ax4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax4 ax4Var = this.b;
        switch (b) {
            case 0:
                ax4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                ax4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                hl.d3(new sza(ax4Var, (byte) 3));
                break;
            default:
                ax4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
