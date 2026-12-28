// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd0 b;

    public /* synthetic */ ad0(qd0 qd0Var, byte b) {
        this.a = b;
        this.b = qd0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd0 qd0Var = this.b;
        switch (b) {
            case 0:
                if (!qd0Var.W) {
                    if (qd0Var.Q <= 0.0f) {
                        qd0Var.v0(!qd0Var.a.w, true, false);
                        break;
                    } else {
                        if (qd0Var.P != null) {
                            qd0Var.I = 1.0f;
                            qd0Var.J = true;
                        }
                        nm.x1(qd0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                qd0Var.getClass();
                qd0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
