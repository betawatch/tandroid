// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ fe5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (mg5Var.q2 && (T instanceof yv1)) {
                    ((yv1) T).ta(true, true);
                    break;
                }
                break;
            case 1:
                mg5Var.dismiss();
                break;
            case 2:
                mg5Var.j2 = null;
                break;
            default:
                mg5Var.x3 = null;
                break;
        }
    }
}
