// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h15 b;
    public final /* synthetic */ qic c;

    public /* synthetic */ n05(h15 h15Var, qic qicVar, byte b) {
        this.a = b;
        this.b = h15Var;
        this.c = qicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        h15 h15Var = this.b;
        switch (b) {
            case 0:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                h15Var.dismiss();
                break;
            case 1:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                h15Var.dismiss();
                break;
            default:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                h15Var.dismiss();
                break;
        }
    }
}
