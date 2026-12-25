// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cm3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ fm3 a;

    public cm3(fm3 fm3Var) {
        this.a = fm3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        fm3 fm3Var = this.a;
        Dialog dialog = fm3Var.z0;
        if (dialog != null) {
            fm3Var.onCancel(dialog);
        }
    }
}
