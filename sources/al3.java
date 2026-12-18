// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class al3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ dl3 a;

    public al3(dl3 dl3Var) {
        this.a = dl3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dl3 dl3Var = this.a;
        Dialog dialog = dl3Var.z0;
        if (dialog != null) {
            dl3Var.onCancel(dialog);
        }
    }
}
