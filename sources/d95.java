// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d95 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc5 b;

    public /* synthetic */ d95(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (jc5Var.n2 && (S instanceof ov1)) {
                    ((ov1) S).ha(true, true);
                    break;
                }
                break;
            case 1:
                jc5Var.dismiss();
                break;
            case 2:
                jc5Var.g2 = null;
                break;
            default:
                jc5Var.u3 = null;
                break;
        }
    }
}
