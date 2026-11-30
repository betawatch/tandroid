// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju4 b;

    public /* synthetic */ iu4(ju4 ju4Var, byte b) {
        this.a = b;
        this.b = ju4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ju4 ju4Var = this.b;
        switch (b) {
            case 0:
                if (ju4Var.d.K == ju4Var) {
                    ju4Var.d.a0 = false;
                    ju4Var.d.b0 = null;
                    ju4Var.d.h();
                    break;
                }
                break;
            default:
                if (ju4Var.d.K == ju4Var && !ju4Var.b) {
                    ju4Var.d.a0 = true;
                    Runnable runnable = ju4Var.d.b0;
                    ju4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
