// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h9b implements qvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ h9b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // qvc
    public final Object run() {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                if (pcbVar.L) {
                    return null;
                }
                az0 az0Var = pcbVar.c;
                w41.a(az0Var, new vab(pcbVar, az0Var));
                return new d51(az0Var, pcbVar.K0);
            default:
                return pcbVar.j();
        }
    }
}
