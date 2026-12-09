// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo4 b;

    public /* synthetic */ oo4(uo4 uo4Var, byte b) {
        this.a = b;
        this.b = uo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uo4 uo4Var = this.b;
        switch (b) {
            case 0:
                bna.J();
                Toast.makeText(uo4Var.getContext(), kh6.M0(bna.E0 ? 2131751576 : 2131751577, null), 0).show();
                break;
            case 1:
                ProfileActivity.w3((Activity) uo4Var.getContext(), false);
                break;
            default:
                uo4Var.n = true;
                try {
                    uo4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
