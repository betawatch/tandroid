// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i9b implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ e65 c;

    public /* synthetic */ i9b(pcb pcbVar, e65 e65Var, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = e65Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        e65 e65Var = this.c;
        pcb pcbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                pcbVar.e2.setLoading(bool.booleanValue());
                if (e65Var != null) {
                    e65Var.y0(bool.booleanValue());
                    break;
                }
                break;
            default:
                pcbVar.e2.setLoading(bool.booleanValue());
                if (e65Var != null) {
                    e65Var.y0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
