// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n35 b;
    public final /* synthetic */ qmc c;

    public /* synthetic */ t25(n35 n35Var, qmc qmcVar, byte b) {
        this.a = b;
        this.b = n35Var;
        this.c = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        n35 n35Var = this.b;
        switch (b) {
            case 0:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                n35Var.dismiss();
                break;
            case 1:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                n35Var.dismiss();
                break;
            default:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                n35Var.dismiss();
                break;
        }
    }
}
