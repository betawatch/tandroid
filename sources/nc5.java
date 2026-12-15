// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf5 b;

    public /* synthetic */ nc5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (sf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    break;
                }
                break;
            case 1:
                sf5Var.dismiss();
                break;
            case 2:
                sf5Var.g2 = null;
                break;
            default:
                sf5Var.u3 = null;
                break;
        }
    }
}
