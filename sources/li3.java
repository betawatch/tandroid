// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class li3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ oi3 a;

    public li3(oi3 oi3Var) {
        this.a = oi3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        oi3 oi3Var = this.a;
        Dialog dialog = oi3Var.w0;
        if (dialog != null) {
            oi3Var.onCancel(dialog);
        }
    }
}
