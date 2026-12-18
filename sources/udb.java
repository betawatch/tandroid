// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class udb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai2 b;

    public /* synthetic */ udb(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ai2 ai2Var = this.b;
        switch (b) {
            case 0:
                ai2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                ai2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ai2Var.a(Boolean.FALSE, null);
                break;
            default:
                cm.f3(new udb(ai2Var, (byte) 2));
                break;
        }
    }
}
