// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax4 b;

    public /* synthetic */ sya(ax4 ax4Var, byte b) {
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
                hm.c3(new sya(ax4Var, (byte) 3));
                break;
            default:
                ax4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
