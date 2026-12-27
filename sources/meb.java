// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class meb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui2 b;

    public /* synthetic */ meb(ui2 ui2Var, byte b) {
        this.a = b;
        this.b = ui2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ui2 ui2Var = this.b;
        switch (b) {
            case 0:
                ui2Var.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 1:
                ui2Var.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 2:
                ui2Var.a(Boolean.FALSE, null);
                break;
            default:
                an.h3(new meb(ui2Var, (byte) 2));
                break;
        }
    }
}
