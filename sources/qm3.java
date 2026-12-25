// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn3 b;

    public /* synthetic */ qm3(cn3 cn3Var, byte b) {
        this.a = b;
        this.b = cn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cn3 cn3Var = this.b;
        switch (b) {
            case 0:
                cn3Var.p(true, false);
                break;
            case 1:
                ss5 ss5Var = cn3Var.N;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                cn3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                cn3Var.c();
                break;
        }
    }
}
