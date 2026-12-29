// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class he5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og5 b;

    public /* synthetic */ he5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (og5Var.q2 && (T instanceof yv1)) {
                    ((yv1) T).ta(true, true);
                    break;
                }
                break;
            case 1:
                og5Var.dismiss();
                break;
            case 2:
                og5Var.j2 = null;
                break;
            default:
                og5Var.x3 = null;
                break;
        }
    }
}
