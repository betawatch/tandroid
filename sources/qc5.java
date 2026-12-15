// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf5 b;

    public /* synthetic */ qc5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (vf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    break;
                }
                break;
            case 1:
                vf5Var.dismiss();
                break;
            case 2:
                vf5Var.g2 = null;
                break;
            default:
                vf5Var.u3 = null;
                break;
        }
    }
}
