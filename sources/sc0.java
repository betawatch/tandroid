// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id0 b;

    public /* synthetic */ sc0(id0 id0Var, byte b) {
        this.a = b;
        this.b = id0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id0 id0Var = this.b;
        switch (b) {
            case 0:
                if (!id0Var.W) {
                    if (id0Var.Q <= 0.0f) {
                        id0Var.u0(!id0Var.a.w, true, false);
                        break;
                    } else {
                        if (id0Var.P != null) {
                            id0Var.I = 1.0f;
                            id0Var.J = true;
                        }
                        cm.w1(id0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                id0Var.getClass();
                id0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
