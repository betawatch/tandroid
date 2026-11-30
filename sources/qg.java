// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0 b;

    public /* synthetic */ qg(nx0 nx0Var, byte b) {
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
            default:
                nx0Var.dismiss();
                break;
        }
    }
}
