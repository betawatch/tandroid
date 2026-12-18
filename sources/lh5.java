// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk5 b;

    public /* synthetic */ lh5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (rk5Var.q2 && (S instanceof zw1)) {
                    ((zw1) S).ma(true, true);
                    break;
                }
                break;
            case 1:
                rk5Var.dismiss();
                break;
            case 2:
                rk5Var.j2 = null;
                break;
            default:
                rk5Var.x3 = null;
                break;
        }
    }
}
