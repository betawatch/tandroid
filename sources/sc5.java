// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf5 b;

    public /* synthetic */ sc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (xf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    break;
                }
                break;
            case 1:
                xf5Var.dismiss();
                break;
            case 2:
                xf5Var.g2 = null;
                break;
            default:
                xf5Var.u3 = null;
                break;
        }
    }
}
