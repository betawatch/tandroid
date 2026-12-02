// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh3 b;

    public /* synthetic */ jh3(uh3 uh3Var, byte b) {
        this.a = b;
        this.b = uh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uh3 uh3Var = this.b;
        switch (b) {
            case 0:
                uh3Var.p(true, false);
                break;
            case 1:
                kj5 kj5Var = uh3Var.K;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                uh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                uh3Var.c();
                break;
        }
    }
}
