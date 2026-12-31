// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jh3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ nh3 a;

    public jh3(nh3 nh3Var) {
        this.a = nh3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        nh3 nh3Var = this.a;
        Dialog dialog = nh3Var.z0;
        if (dialog != null) {
            nh3Var.onCancel(dialog);
        }
    }
}
