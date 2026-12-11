// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy2 b;

    public /* synthetic */ iy2(vy2 vy2Var, byte b) {
        this.a = b;
        this.b = vy2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vy2 vy2Var = this.b;
        switch (b) {
            case 0:
                vy2Var.K = false;
                vy2Var.z.invalidate();
                vy2Var.b();
                break;
            case 1:
                Activity activity = vy2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(5)));
                }
                vy2Var.K = false;
                vy2Var.z.invalidate();
                vy2Var.b();
                break;
            case 2:
                ty2 ty2Var = vy2Var.l;
                if (ty2Var != null) {
                    ty2Var.N();
                }
                vy2Var.d();
                break;
            default:
                ty2 ty2Var2 = vy2Var.l;
                if (ty2Var2 != null) {
                    ty2Var2.p();
                }
                vy2Var.d();
                break;
        }
    }
}
