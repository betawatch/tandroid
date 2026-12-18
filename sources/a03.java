// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n03 b;

    public /* synthetic */ a03(n03 n03Var, byte b) {
        this.a = b;
        this.b = n03Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        n03 n03Var = this.b;
        switch (b) {
            case 0:
                n03Var.K = false;
                n03Var.z.invalidate();
                n03Var.b();
                break;
            case 1:
                Activity activity = n03Var.w;
                if (activity instanceof LaunchActivity) {
                    LaunchActivity launchActivity = (LaunchActivity) activity;
                    if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                        launchActivity.N().getLastFragment().dismissCurrentDialog();
                    }
                    launchActivity.t0(new PremiumPreviewFragment(0, PremiumPreviewFragment.w0(5)));
                }
                n03Var.K = false;
                n03Var.z.invalidate();
                n03Var.b();
                break;
            case 2:
                l03 l03Var = n03Var.l;
                if (l03Var != null) {
                    l03Var.R();
                }
                n03Var.d();
                break;
            default:
                l03 l03Var2 = n03Var.l;
                if (l03Var2 != null) {
                    l03Var2.u();
                }
                n03Var.d();
                break;
        }
    }
}
