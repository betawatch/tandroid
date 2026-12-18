// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l9b implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ l9b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.V1();
                break;
            case 1:
                vbd.W0(pcbVar.a, pcbVar.K0, pcbVar.getContext());
                break;
            default:
                pcbVar.V1();
                break;
        }
    }
}
