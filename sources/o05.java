// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i15 b;
    public final /* synthetic */ qic c;

    public /* synthetic */ o05(i15 i15Var, qic qicVar, byte b) {
        this.a = b;
        this.b = i15Var;
        this.c = qicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                i15Var.dismiss();
                break;
            case 1:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                i15Var.dismiss();
                break;
            default:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                i15Var.dismiss();
                break;
        }
    }
}
