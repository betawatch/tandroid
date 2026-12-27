// default package

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class szb extends am3 {
    public AlertDialog E0;
    public DialogInterface.OnCancelListener F0;
    public AlertDialog G0;

    @Override // am3
    public final Dialog P() {
        AlertDialog alertDialog = this.E0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.v0 = false;
        AlertDialog alertDialog2 = this.G0;
        if (alertDialog2 != null) {
            return alertDialog2;
        }
        Context n = n();
        g4h.h(n);
        AlertDialog create = new AlertDialog.Builder(n).create();
        this.G0 = create;
        return create;
    }

    @Override // am3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.F0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
