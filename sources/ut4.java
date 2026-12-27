// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt4 b;

    public /* synthetic */ ut4(zt4 zt4Var, byte b) {
        this.a = b;
        this.b = zt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zt4 zt4Var = this.b;
        switch (b) {
            case 0:
                pwa.L();
                Toast.makeText(zt4Var.getContext(), oo6.M0(pwa.F0 ? 2131751541 : 2131751542, null), 0).show();
                break;
            case 1:
                ProfileActivity.J3((Activity) zt4Var.getContext(), false);
                break;
            default:
                zt4Var.n = true;
                try {
                    zt4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
