// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0 b;

    public /* synthetic */ rh(my0 my0Var, byte b) {
        this.a = b;
        this.b = my0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                my0Var.dismiss();
                break;
            case 1:
                my0Var.I(((Integer) view.getTag()).intValue());
                break;
            case 2:
                my0Var.dismiss();
                break;
            case 3:
                my0Var.dismiss();
                break;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    my0Var.dismiss();
                    break;
                }
                break;
            case 5:
                my0Var.dismiss();
                break;
            case 6:
                my0Var.dismiss();
                break;
            case 7:
                my0Var.dismiss();
                break;
            default:
                my0Var.dismiss();
                break;
        }
    }
}
