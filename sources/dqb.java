// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iqb b;

    public /* synthetic */ dqb(iqb iqbVar, byte b) {
        this.a = b;
        this.b = iqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.b;
        switch (b) {
            case 0:
                iqbVar.b();
                break;
            case 1:
                cm.f3(new dqb(iqbVar, (byte) 0));
                break;
            case 2:
                iqbVar.dismiss();
                break;
            default:
                nx9 nx9Var = iqbVar.L;
                if (nx9Var != null) {
                    nx9Var.a(null);
                    iqbVar.L = null;
                }
                iqbVar.dismiss();
                break;
        }
    }
}
