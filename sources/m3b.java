// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz4 b;

    public /* synthetic */ m3b(gz4 gz4Var, byte b) {
        this.a = b;
        this.b = gz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gz4 gz4Var = this.b;
        switch (b) {
            case 0:
                gz4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                gz4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ul.e3(new m3b(gz4Var, (byte) 3));
                break;
            default:
                gz4Var.a(Boolean.FALSE, null);
                break;
        }
    }
}
