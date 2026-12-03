// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oh3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ rh3 a;

    public oh3(rh3 rh3Var) {
        this.a = rh3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        rh3 rh3Var = this.a;
        Dialog dialog = rh3Var.w0;
        if (dialog != null) {
            rh3Var.onCancel(dialog);
        }
    }
}
