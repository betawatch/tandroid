// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mi3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ pi3 a;

    public mi3(pi3 pi3Var) {
        this.a = pi3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        pi3 pi3Var = this.a;
        Dialog dialog = pi3Var.w0;
        if (dialog != null) {
            pi3Var.onCancel(dialog);
        }
    }
}
