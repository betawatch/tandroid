// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
