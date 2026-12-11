// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class no4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so4 b;

    public /* synthetic */ no4(so4 so4Var, byte b) {
        this.a = b;
        this.b = so4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        so4 so4Var = this.b;
        switch (b) {
            case 0:
                uma.J();
                Toast.makeText(so4Var.getContext(), jh6.M0(uma.E0 ? 2131751577 : 2131751578, null), 0).show();
                break;
            case 1:
                ProfileActivity.x3((Activity) so4Var.getContext(), false);
                break;
            default:
                so4Var.n = true;
                try {
                    so4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
