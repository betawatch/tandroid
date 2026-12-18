// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mi4(ui4 ui4Var, int i, byte b) {
        this.a = b;
        this.b = ui4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ui4 ui4Var = this.b;
        switch (b) {
            case 0:
                ij4 ij4Var = ui4Var.g0;
                if (ij4Var != null) {
                    ij4Var.b(ui4Var, i);
                }
                ui4Var.g();
                break;
            case 1:
                ui4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                ui4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                ui4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
