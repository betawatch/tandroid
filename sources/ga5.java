// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd5 b;

    public /* synthetic */ ga5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (nd5Var.n2 && (S instanceof bw1)) {
                    ((bw1) S).ia(true, true);
                    break;
                }
                break;
            case 1:
                nd5Var.dismiss();
                break;
            case 2:
                nd5Var.g2 = null;
                break;
            default:
                nd5Var.u3 = null;
                break;
        }
    }
}
