// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe5 b;

    public /* synthetic */ rb5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (xe5Var.n2 && (S instanceof kw1)) {
                    ((kw1) S).ia(true, true);
                    break;
                }
                break;
            case 1:
                xe5Var.dismiss();
                break;
            case 2:
                xe5Var.g2 = null;
                break;
            default:
                xe5Var.u3 = null;
                break;
        }
    }
}
