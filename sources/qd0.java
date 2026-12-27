// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge0 b;

    public /* synthetic */ qd0(ge0 ge0Var, byte b) {
        this.a = b;
        this.b = ge0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ge0 ge0Var = this.b;
        switch (b) {
            case 0:
                if (!ge0Var.W) {
                    if (ge0Var.Q <= 0.0f) {
                        ge0Var.v0(!ge0Var.a.w, true, false);
                        break;
                    } else {
                        if (ge0Var.P != null) {
                            ge0Var.I = 1.0f;
                            ge0Var.J = true;
                        }
                        an.x1(ge0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                ge0Var.getClass();
                ge0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
