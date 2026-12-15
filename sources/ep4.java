// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp4 b;

    public /* synthetic */ ep4(jp4 jp4Var, byte b) {
        this.a = b;
        this.b = jp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jp4 jp4Var = this.b;
        switch (b) {
            case 0:
                hoa.J();
                Toast.makeText(jp4Var.getContext(), ii6.M0(hoa.F0 ? 2131751577 : 2131751578, null), 0).show();
                break;
            case 1:
                ProfileActivity.x3((Activity) jp4Var.getContext(), false);
                break;
            default:
                jp4Var.n = true;
                try {
                    jp4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
