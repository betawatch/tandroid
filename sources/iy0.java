// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0 b;

    public /* synthetic */ iy0(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                my0 my0Var = vy0Var.c;
                bm.E2(my0Var);
                vy0Var.f1.getLayoutContainer().addView(my0Var);
                break;
            case 1:
                vy0Var.dismiss();
                break;
            case 2:
                try {
                    vy0Var.F();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 3:
                vy0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                vy0Var.dismiss();
                dv7.f(njc.t0).k(dv7.W2, new Object[0]);
                bm.g3(new lm6((byte) 19), 220L);
                break;
            default:
                vy0Var.b0 = true;
                vy0Var.c0 = true;
                break;
        }
    }
}
