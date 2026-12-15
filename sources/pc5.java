// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf5 b;

    public /* synthetic */ pc5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (uf5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).fa(true, true);
                    break;
                }
                break;
            case 1:
                uf5Var.dismiss();
                break;
            case 2:
                uf5Var.g2 = null;
                break;
            default:
                uf5Var.u3 = null;
                break;
        }
    }
}
