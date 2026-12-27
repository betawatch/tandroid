// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class heb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a55 b;

    public /* synthetic */ heb(a55 a55Var, byte b) {
        this.a = b;
        this.b = a55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a55 a55Var = this.b;
        switch (b) {
            case 0:
                a55Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                a55Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                an.h3(new heb(a55Var, (byte) 3));
                break;
            default:
                a55Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
