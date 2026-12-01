// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c95 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc5 b;

    public /* synthetic */ c95(jc5 jc5Var, byte b) {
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
                    ((ov1) S).ia(true, true);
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
