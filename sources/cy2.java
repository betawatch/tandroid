// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py2 b;

    public /* synthetic */ cy2(py2 py2Var, byte b) {
        this.a = b;
        this.b = py2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        py2 py2Var = this.b;
        switch (b) {
            case 0:
                py2Var.K = false;
                py2Var.z.invalidate();
                py2Var.b();
                break;
            case 1:
                Activity activity = py2Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(5)));
                }
                py2Var.K = false;
                py2Var.z.invalidate();
                py2Var.b();
                break;
            case 2:
                ny2 ny2Var = py2Var.l;
                if (ny2Var != null) {
                    ny2Var.N();
                }
                py2Var.d();
                break;
            default:
                ny2 ny2Var2 = py2Var.l;
                if (ny2Var2 != null) {
                    ny2Var2.p();
                }
                py2Var.d();
                break;
        }
    }
}
