// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
