// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wla b;

    public /* synthetic */ nla(wla wlaVar, byte b) {
        this.a = b;
        this.b = wlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wla wlaVar = this.b;
        switch (b) {
            case 0:
                wlaVar.V0(false);
                break;
            case 1:
                wlaVar.V0(true);
                break;
            case 2:
                pcb pcbVar = new pcb(wlaVar.getContext(), wlaVar.S1, wlaVar.T1, wlaVar.K0, null);
                long j = wlaVar.W1.id;
                String str = wlaVar.Z1;
                pcbVar.p3 = true;
                afb.v(pcbVar.a, false).H(j, new tv9(pcbVar, str, (byte) 12));
                break;
            case 3:
                v00.W0(wlaVar.K0, wlaVar.getContext(), wlaVar.W1);
                break;
            case 4:
                new vgb(wlaVar.getContext(), wlaVar.K0).show();
                break;
            default:
                wlaVar.dismiss();
                break;
        }
    }
}
