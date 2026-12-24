// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c95 b;
    public final /* synthetic */ kyc c;

    public /* synthetic */ i85(c95 c95Var, kyc kycVar, byte b) {
        this.a = b;
        this.b = c95Var;
        this.c = kycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.c;
        c95 c95Var = this.b;
        switch (b) {
            case 0:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                c95Var.dismiss();
                break;
            case 1:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                c95Var.dismiss();
                break;
            default:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                c95Var.dismiss();
                break;
        }
    }
}
