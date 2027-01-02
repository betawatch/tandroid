// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw2 b;

    public /* synthetic */ pv2(aw2 aw2Var, byte b) {
        this.a = b;
        this.b = aw2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        aw2 aw2Var = this.b;
        switch (b) {
            case 0:
                aw2Var.K = false;
                aw2Var.z.invalidate();
                aw2Var.b();
                break;
            case 1:
                Activity activity = aw2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                        launchActivity.O().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.u0(new PremiumPreviewFragment(0, PremiumPreviewFragment.x0(5)));
                }
                aw2Var.K = false;
                aw2Var.z.invalidate();
                aw2Var.b();
                break;
            case 2:
                yv2 yv2Var = aw2Var.l;
                if (yv2Var != null) {
                    yv2Var.m2();
                }
                aw2Var.d();
                break;
            default:
                yv2 yv2Var2 = aw2Var.l;
                if (yv2Var2 != null) {
                    yv2Var2.l0();
                }
                aw2Var.d();
                break;
        }
    }
}
