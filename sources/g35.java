// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a45 b;
    public final /* synthetic */ cqc c;

    public /* synthetic */ g35(a45 a45Var, cqc cqcVar, byte b) {
        this.a = b;
        this.b = a45Var;
        this.c = cqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.c;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                a45Var.dismiss();
                break;
            case 1:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                a45Var.dismiss();
                break;
            default:
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                a45Var.dismiss();
                break;
        }
    }
}
