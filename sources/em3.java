// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class em3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ hm3 a;

    public em3(hm3 hm3Var) {
        this.a = hm3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        hm3 hm3Var = this.a;
        Dialog dialog = hm3Var.z0;
        if (dialog != null) {
            hm3Var.onCancel(dialog);
        }
    }
}
