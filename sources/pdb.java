// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c45 b;

    public /* synthetic */ pdb(c45 c45Var, byte b) {
        this.a = b;
        this.b = c45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c45 c45Var = this.b;
        switch (b) {
            case 0:
                c45Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                c45Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                cm.f3(new pdb(c45Var, (byte) 3));
                break;
            default:
                c45Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
