// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu4 b;

    public /* synthetic */ cu4(hu4 hu4Var, byte b) {
        this.a = b;
        this.b = hu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hu4 hu4Var = this.b;
        switch (b) {
            case 0:
                yxa.L();
                Toast.makeText(hu4Var.getContext(), xo6.M0(yxa.F0 ? 2131751541 : 2131751542, null), 0).show();
                break;
            case 1:
                ProfileActivity.J3((Activity) hu4Var.getContext(), false);
                break;
            default:
                hu4Var.n = true;
                try {
                    hu4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
