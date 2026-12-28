// default package

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class unb extends cj3 {
    public AlertDialog E0;
    public DialogInterface.OnCancelListener F0;
    public AlertDialog G0;

    @Override // cj3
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
        dvh.h(n);
        AlertDialog create = new AlertDialog.Builder(n).create();
        this.G0 = create;
        return create;
    }

    @Override // cj3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.F0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
