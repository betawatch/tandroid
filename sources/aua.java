// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class aua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de2 b;

    public /* synthetic */ aua(de2 de2Var, byte b) {
        this.a = b;
        this.b = de2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de2 de2Var = this.b;
        switch (b) {
            case 0:
                de2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                de2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                de2Var.a(Boolean.FALSE, null);
                break;
            default:
                pm.h3(new aua(de2Var, (byte) 2));
                break;
        }
    }
}
