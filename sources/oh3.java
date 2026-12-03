// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
