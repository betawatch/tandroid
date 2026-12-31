// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn4 b;

    public /* synthetic */ mn4(rn4 rn4Var, byte b) {
        this.a = b;
        this.b = rn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rn4 rn4Var = this.b;
        switch (b) {
            case 0:
                oia.L();
                Toast.makeText(rn4Var.getContext(), rf6.M0(oia.F0 ? 2131751541 : 2131751542, null), 0).show();
                break;
            case 1:
                ProfileActivity.J3((Activity) rn4Var.getContext(), false);
                break;
            default:
                rn4Var.n = true;
                try {
                    rn4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
