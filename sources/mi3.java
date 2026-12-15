// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
