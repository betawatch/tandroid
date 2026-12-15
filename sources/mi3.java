// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
