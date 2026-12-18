// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u75 b;
    public final /* synthetic */ yvc c;

    public /* synthetic */ a75(u75 u75Var, yvc yvcVar, byte b) {
        this.a = b;
        this.b = u75Var;
        this.c = yvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.c;
        u75 u75Var = this.b;
        switch (b) {
            case 0:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                u75Var.dismiss();
                break;
            case 1:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                u75Var.dismiss();
                break;
            default:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                u75Var.dismiss();
                break;
        }
    }
}
