// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi2 b;

    public /* synthetic */ lfb(vi2 vi2Var, byte b) {
        this.a = b;
        this.b = vi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vi2 vi2Var = this.b;
        switch (b) {
            case 0:
                vi2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                vi2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                vi2Var.a(Boolean.FALSE, null);
                break;
            default:
                an.h3(new lfb(vi2Var, (byte) 2));
                break;
        }
    }
}
