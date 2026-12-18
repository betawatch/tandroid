// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ e65 c;

    public /* synthetic */ j9b(pcb pcbVar, e65 e65Var, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = e65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e65 e65Var = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                if (e65Var != null) {
                    e65Var.dismiss();
                    pcbVar.P0 = true;
                }
                pcbVar.dismiss();
                break;
            default:
                if (e65Var != null) {
                    e65Var.dismiss();
                    pcbVar.P0 = true;
                }
                pcbVar.dismiss();
                break;
        }
    }
}
