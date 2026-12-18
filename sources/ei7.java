// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui7 b;

    public /* synthetic */ ei7(ui7 ui7Var, byte b) {
        this.a = b;
        this.b = ui7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ui7 ui7Var = this.b;
        switch (b) {
            case 0:
                ui7Var.l();
                break;
            case 1:
                ui7Var.getClass();
                a7b.f(false);
                a7b a7bVar = ui7Var.l0;
                if (a7bVar != null) {
                    a7bVar.b(ui7Var.I);
                }
                cm.f3(new ei7(ui7Var, b2));
                break;
            case 2:
                a7b.f(false);
                a7b a7bVar2 = ui7Var.l0;
                if (a7bVar2 != null) {
                    a7bVar2.b(ui7Var.I);
                }
                cm.f3(new ei7(ui7Var, (byte) 3));
                break;
            default:
                ui7Var.k();
                break;
        }
    }
}
