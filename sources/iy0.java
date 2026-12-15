// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                    bg4.g(e, true);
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
                rv7.f(dlc.t0).k(rv7.W2, new Object[0]);
                bm.g3(new kn6((byte) 18), 220L);
                break;
            default:
                vy0Var.b0 = true;
                vy0Var.c0 = true;
                break;
        }
    }
}
