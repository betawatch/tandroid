// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv4 b;

    public /* synthetic */ ev4(fv4 fv4Var, byte b) {
        this.a = b;
        this.b = fv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fv4 fv4Var = this.b;
        switch (b) {
            case 0:
                if (fv4Var.d.K == fv4Var) {
                    fv4Var.d.a0 = false;
                    fv4Var.d.b0 = null;
                    fv4Var.d.h();
                    break;
                }
                break;
            default:
                if (fv4Var.d.K == fv4Var && !fv4Var.b) {
                    fv4Var.d.a0 = true;
                    Runnable runnable = fv4Var.d.b0;
                    fv4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
