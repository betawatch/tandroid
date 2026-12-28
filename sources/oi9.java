// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui9 b;

    public /* synthetic */ oi9(ui9 ui9Var, byte b) {
        this.a = b;
        this.b = ui9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ui9 ui9Var = this.b;
        switch (b) {
            case 0:
                ti9 ti9Var = ui9Var.a;
                if (ti9Var != null) {
                    ti9Var.D();
                    break;
                }
                break;
            case 1:
                ui9Var.c.a(ui9Var.r);
                si9 si9Var = ui9Var.d;
                si9Var.getClass();
                si9Var.postRunnable(new ri9(si9Var, (byte) 1));
                ui9Var.d = null;
                break;
            default:
                ui9Var.c.q(ui9Var.y);
                break;
        }
    }
}
