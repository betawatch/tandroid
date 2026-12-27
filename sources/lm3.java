// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm3 b;

    public /* synthetic */ lm3(xm3 xm3Var, byte b) {
        this.a = b;
        this.b = xm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm3 xm3Var = this.b;
        switch (b) {
            case 0:
                xm3Var.p(true, false);
                break;
            case 1:
                ns5 ns5Var = xm3Var.N;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                xm3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                xm3Var.c();
                break;
        }
    }
}
