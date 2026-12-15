// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip4 b;

    public /* synthetic */ dp4(ip4 ip4Var, byte b) {
        this.a = b;
        this.b = ip4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ip4 ip4Var = this.b;
        switch (b) {
            case 0:
                goa.J();
                Toast.makeText(ip4Var.getContext(), hi6.M0(goa.F0 ? 2131751577 : 2131751578, null), 0).show();
                break;
            case 1:
                ProfileActivity.x3((Activity) ip4Var.getContext(), false);
                break;
            default:
                ip4Var.n = true;
                try {
                    ip4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
