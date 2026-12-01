// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx0 b;

    public /* synthetic */ lx0(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                px0 px0Var = yx0Var.c;
                gl.C2(px0Var);
                yx0Var.f1.getLayoutContainer().addView(px0Var);
                break;
            case 1:
                yx0Var.dismiss();
                break;
            case 2:
                try {
                    yx0Var.F();
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 3:
                yx0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                yx0Var.dismiss();
                or7.f(dgc.t0).k(or7.U2, new Object[0]);
                gl.e3(new wj6((byte) 18), 220L);
                break;
            default:
                yx0Var.b0 = true;
                yx0Var.c0 = true;
                break;
        }
    }
}
