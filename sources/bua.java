// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw4 b;

    public /* synthetic */ bua(rw4 rw4Var, byte b) {
        this.a = b;
        this.b = rw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rw4 rw4Var = this.b;
        switch (b) {
            case 0:
                rw4Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                rw4Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                rw4Var.a(Boolean.FALSE, null);
                break;
            default:
                pm.h3(new bua(rw4Var, (byte) 2));
                break;
        }
    }
}
