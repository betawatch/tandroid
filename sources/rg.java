// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0 b;

    public /* synthetic */ rg(nx0 nx0Var, byte b) {
        this.a = b;
        this.b = nx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                nx0Var.dismiss();
                break;
            case 1:
                nx0Var.I(((Integer) view.getTag()).intValue());
                break;
            case 2:
                nx0Var.dismiss();
                break;
            case 3:
                nx0Var.dismiss();
                break;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    nx0Var.dismiss();
                    break;
                }
                break;
            case 5:
                nx0Var.dismiss();
                break;
            case 6:
                nx0Var.dismiss();
                break;
            case 7:
                nx0Var.dismiss();
                break;
            case 8:
                nx0Var.dismiss();
                break;
            default:
                nx0Var.dismiss();
                break;
        }
    }
}
