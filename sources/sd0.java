// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie0 b;

    public /* synthetic */ sd0(ie0 ie0Var, byte b) {
        this.a = b;
        this.b = ie0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie0 ie0Var = this.b;
        switch (b) {
            case 0:
                if (!ie0Var.W) {
                    if (ie0Var.Q <= 0.0f) {
                        ie0Var.u0(!ie0Var.a.w, true, false);
                        break;
                    } else {
                        if (ie0Var.P != null) {
                            ie0Var.I = 1.0f;
                            ie0Var.J = true;
                        }
                        cn.x1(ie0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                ie0Var.getClass();
                ie0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
