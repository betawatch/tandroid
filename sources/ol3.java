// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl3 b;

    public /* synthetic */ ol3(zl3 zl3Var, byte b) {
        this.a = b;
        this.b = zl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zl3 zl3Var = this.b;
        switch (b) {
            case 0:
                zl3Var.p(true, false);
                break;
            case 1:
                pr5 pr5Var = zl3Var.N;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                zl3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                zl3Var.c();
                break;
        }
    }
}
