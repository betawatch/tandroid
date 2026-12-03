// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class by2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy2 b;

    public /* synthetic */ by2(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.K = false;
                oy2Var.z.invalidate();
                oy2Var.b();
                break;
            case 1:
                Activity activity = oy2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(5)));
                }
                oy2Var.K = false;
                oy2Var.z.invalidate();
                oy2Var.b();
                break;
            case 2:
                my2 my2Var = oy2Var.l;
                if (my2Var != null) {
                    my2Var.N();
                }
                oy2Var.d();
                break;
            default:
                my2 my2Var2 = oy2Var.l;
                if (my2Var2 != null) {
                    my2Var2.p();
                }
                oy2Var.d();
                break;
        }
    }
}
