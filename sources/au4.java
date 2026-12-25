// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class au4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu4 b;

    public /* synthetic */ au4(fu4 fu4Var, byte b) {
        this.a = b;
        this.b = fu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fu4 fu4Var = this.b;
        switch (b) {
            case 0:
                xwa.L();
                Toast.makeText(fu4Var.getContext(), uo6.M0(xwa.F0 ? 2131751541 : 2131751542, null), 0).show();
                break;
            case 1:
                ProfileActivity.J3((Activity) fu4Var.getContext(), false);
                break;
            default:
                fu4Var.n = true;
                try {
                    fu4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
