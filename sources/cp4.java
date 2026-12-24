// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp4 b;

    public /* synthetic */ cp4(hp4 hp4Var, byte b) {
        this.a = b;
        this.b = hp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hp4 hp4Var = this.b;
        switch (b) {
            case 0:
                hqa.L();
                Toast.makeText(hp4Var.getContext(), wi6.M0(hqa.G0 ? 2131751574 : 2131751575, null), 0).show();
                break;
            case 1:
                ProfileActivity.z3((Activity) hp4Var.getContext(), false);
                break;
            default:
                hp4Var.n = true;
                try {
                    hp4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
