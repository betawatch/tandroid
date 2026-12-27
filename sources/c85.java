// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w85 b;
    public final /* synthetic */ ege c;

    public /* synthetic */ c85(w85 w85Var, ege egeVar, byte b) {
        this.a = b;
        this.b = w85Var;
        this.c = egeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ege egeVar = this.c;
        w85 w85Var = this.b;
        switch (b) {
            case 0:
                if (egeVar != null) {
                    egeVar.a(Boolean.FALSE);
                }
                w85Var.dismiss();
                break;
            case 1:
                if (egeVar != null) {
                    egeVar.a(Boolean.FALSE);
                }
                w85Var.dismiss();
                break;
            default:
                if (egeVar != null) {
                    egeVar.a(Boolean.FALSE);
                }
                w85Var.dismiss();
                break;
        }
    }
}
