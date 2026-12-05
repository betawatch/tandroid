// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
