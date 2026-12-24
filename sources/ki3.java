// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ki3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ ni3 a;

    public ki3(ni3 ni3Var) {
        this.a = ni3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ni3 ni3Var = this.a;
        Dialog dialog = ni3Var.w0;
        if (dialog != null) {
            ni3Var.onCancel(dialog);
        }
    }
}
