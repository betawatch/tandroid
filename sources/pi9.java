// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi9 b;

    public /* synthetic */ pi9(qi9 qi9Var, byte b) {
        this.a = b;
        this.b = qi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qi9 qi9Var = this.b;
        switch (b) {
            case 0:
                si9 si9Var = qi9Var.b.d;
                if (si9Var != null) {
                    si9Var.postRunnable(si9Var.x);
                    break;
                }
                break;
            case 1:
                si9 si9Var2 = qi9Var.b.d;
                if (si9Var2 != null) {
                    si9Var2.postRunnable(si9Var2.x);
                    break;
                }
                break;
            default:
                ui9 ui9Var = qi9Var.b;
                si9 si9Var3 = ui9Var.d;
                si9Var3.getClass();
                si9Var3.postRunnable(new ri9(si9Var3, (byte) 1));
                ui9Var.d = null;
                break;
        }
    }
}
