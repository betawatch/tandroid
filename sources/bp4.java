// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp4 b;

    public /* synthetic */ bp4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                doa.J();
                Toast.makeText(gp4Var.getContext(), fi6.M0(doa.F0 ? 2131751577 : 2131751578, null), 0).show();
                break;
            case 1:
                ProfileActivity.x3((Activity) gp4Var.getContext(), false);
                break;
            default:
                gp4Var.n = true;
                try {
                    gp4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
