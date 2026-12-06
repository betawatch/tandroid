// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg2 b;

    public /* synthetic */ r3b(lg2 lg2Var, byte b) {
        this.a = b;
        this.b = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lg2 lg2Var = this.b;
        switch (b) {
            case 0:
                lg2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                lg2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                lg2Var.a(Boolean.FALSE, null);
                break;
            default:
                ul.e3(new r3b(lg2Var, (byte) 2));
                break;
        }
    }
}
