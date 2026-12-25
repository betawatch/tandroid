// default package

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class syb extends fm3 {
    public AlertDialog E0;
    public DialogInterface.OnCancelListener F0;
    public AlertDialog G0;

    @Override // fm3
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
        rjf.h(n);
        AlertDialog create = new AlertDialog.Builder(n).create();
        this.G0 = create;
        return create;
    }

    @Override // fm3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.F0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
