// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ph3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ sh3 a;

    public ph3(sh3 sh3Var) {
        this.a = sh3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        sh3 sh3Var = this.a;
        Dialog dialog = sh3Var.w0;
        if (dialog != null) {
            sh3Var.onCancel(dialog);
        }
    }
}
