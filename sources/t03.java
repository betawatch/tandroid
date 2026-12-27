// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g13 b;

    public /* synthetic */ t03(g13 g13Var, byte b) {
        this.a = b;
        this.b = g13Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g13 g13Var = this.b;
        switch (b) {
            case 0:
                g13Var.K = false;
                g13Var.z.invalidate();
                g13Var.b();
                break;
            case 1:
                Activity activity = g13Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                g13Var.K = false;
                g13Var.z.invalidate();
                g13Var.b();
                break;
            case 2:
                e13 e13Var = g13Var.l;
                if (e13Var != null) {
                    e13Var.R();
                }
                g13Var.d();
                break;
            default:
                e13 e13Var2 = g13Var.l;
                if (e13Var2 != null) {
                    e13Var2.v();
                }
                g13Var.d();
                break;
        }
    }
}
