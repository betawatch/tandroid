// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl5 b;

    public /* synthetic */ ji5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (pl5Var.q2 && (T instanceof rx1)) {
                    ((rx1) T).ta(true, true);
                    break;
                }
                break;
            case 1:
                pl5Var.dismiss();
                break;
            case 2:
                pl5Var.j2 = null;
                break;
            default:
                pl5Var.x3 = null;
                break;
        }
    }
}
