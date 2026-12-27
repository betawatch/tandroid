// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h13 b;

    public /* synthetic */ u03(h13 h13Var, byte b) {
        this.a = b;
        this.b = h13Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h13 h13Var = this.b;
        switch (b) {
            case 0:
                h13Var.K = false;
                h13Var.z.invalidate();
                h13Var.b();
                break;
            case 1:
                Activity activity = h13Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                h13Var.K = false;
                h13Var.z.invalidate();
                h13Var.b();
                break;
            case 2:
                f13 f13Var = h13Var.l;
                if (f13Var != null) {
                    f13Var.R();
                }
                h13Var.d();
                break;
            default:
                f13 f13Var2 = h13Var.l;
                if (f13Var2 != null) {
                    f13Var2.v();
                }
                h13Var.d();
                break;
        }
    }
}
