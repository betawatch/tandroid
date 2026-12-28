// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class e4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg2 b;

    public /* synthetic */ e4b(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                jg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                jg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                jg2Var.a(Boolean.FALSE, null);
                break;
            default:
                nm.h3(new e4b(jg2Var, (byte) 2));
                break;
        }
    }
}
