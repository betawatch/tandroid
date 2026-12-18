// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ni4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui4 b;
    public final /* synthetic */ ti4 c;

    public /* synthetic */ ni4(ui4 ui4Var, ti4 ti4Var, byte b) {
        this.a = b;
        this.b = ui4Var;
        this.c = ti4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti4 ti4Var = this.c;
        ui4 ui4Var = this.b;
        switch (b) {
            case 0:
                ui4Var.k(ti4Var, null);
                ti4Var.f.freeResources();
                break;
            default:
                ti4Var.l = null;
                ui4Var.H0.remove(ti4Var);
                ti4Var.k = true;
                break;
        }
    }
}
