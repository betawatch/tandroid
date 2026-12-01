// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx2 b;

    public /* synthetic */ ix2(vx2 vx2Var, byte b) {
        this.a = b;
        this.b = vx2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vx2 vx2Var = this.b;
        switch (b) {
            case 0:
                vx2Var.K = false;
                vx2Var.z.invalidate();
                vx2Var.b();
                break;
            case 1:
                Activity activity = vx2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(5)));
                }
                vx2Var.K = false;
                vx2Var.z.invalidate();
                vx2Var.b();
                break;
            case 2:
                tx2 tx2Var = vx2Var.l;
                if (tx2Var != null) {
                    tx2Var.N();
                }
                vx2Var.d();
                break;
            default:
                tx2 tx2Var2 = vx2Var.l;
                if (tx2Var2 != null) {
                    tx2Var2.p();
                }
                vx2Var.d();
                break;
        }
    }
}
