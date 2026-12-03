// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni3 b;

    public /* synthetic */ ci3(ni3 ni3Var, byte b) {
        this.a = b;
        this.b = ni3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni3 ni3Var = this.b;
        switch (b) {
            case 0:
                ni3Var.p(true, false);
                break;
            case 1:
                fk5 fk5Var = ni3Var.K;
                if (fk5Var != null) {
                    fk5Var.f(true);
                }
                ni3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                ni3Var.c();
                break;
        }
    }
}
