// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
