// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty2 b;

    public /* synthetic */ gy2(ty2 ty2Var, byte b) {
        this.a = b;
        this.b = ty2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ty2 ty2Var = this.b;
        switch (b) {
            case 0:
                ty2Var.K = false;
                ty2Var.z.invalidate();
                ty2Var.b();
                break;
            case 1:
                Activity activity = ty2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(5)));
                }
                ty2Var.K = false;
                ty2Var.z.invalidate();
                ty2Var.b();
                break;
            case 2:
                ry2 ry2Var = ty2Var.l;
                if (ry2Var != null) {
                    ry2Var.N();
                }
                ty2Var.d();
                break;
            default:
                ry2 ry2Var2 = ty2Var.l;
                if (ry2Var2 != null) {
                    ry2Var2.p();
                }
                ty2Var.d();
                break;
        }
    }
}
