// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class f4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a15 b;

    public /* synthetic */ f4b(a15 a15Var, byte b) {
        this.a = b;
        this.b = a15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a15 a15Var = this.b;
        switch (b) {
            case 0:
                a15Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                a15Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                a15Var.a(Boolean.FALSE, null);
                break;
            default:
                nm.h3(new f4b(a15Var, (byte) 2));
                break;
        }
    }
}
