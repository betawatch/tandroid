// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul5 b;

    public /* synthetic */ oi5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (ul5Var.q2 && (T instanceof wx1)) {
                    ((wx1) T).qa(true, true);
                    break;
                }
                break;
            case 1:
                ul5Var.dismiss();
                break;
            case 2:
                ul5Var.j2 = null;
                break;
            default:
                ul5Var.x3 = null;
                break;
        }
    }
}
