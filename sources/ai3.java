// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ai3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ di3 a;

    public ai3(di3 di3Var) {
        this.a = di3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        di3 di3Var = this.a;
        Dialog dialog = di3Var.w0;
        if (dialog != null) {
            di3Var.onCancel(dialog);
        }
    }
}
