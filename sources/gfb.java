// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b55 b;

    public /* synthetic */ gfb(b55 b55Var, byte b) {
        this.a = b;
        this.b = b55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b55 b55Var = this.b;
        switch (b) {
            case 0:
                b55Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                b55Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                an.h3(new gfb(b55Var, (byte) 3));
                break;
            default:
                b55Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
