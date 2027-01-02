// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd0 b;

    public /* synthetic */ uc0(kd0 kd0Var, byte b) {
        this.a = b;
        this.b = kd0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kd0 kd0Var = this.b;
        switch (b) {
            case 0:
                if (!kd0Var.W) {
                    if (kd0Var.Q <= 0.0f) {
                        kd0Var.v0(!kd0Var.a.w, true, false);
                        break;
                    } else {
                        if (kd0Var.P != null) {
                            kd0Var.I = 1.0f;
                            kd0Var.J = true;
                        }
                        pm.x1(kd0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                kd0Var.getClass();
                kd0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
