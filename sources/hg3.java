// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hg3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ kg3 a;

    public hg3(kg3 kg3Var) {
        this.a = kg3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        kg3 kg3Var = this.a;
        Dialog dialog = kg3Var.z0;
        if (dialog != null) {
            kg3Var.onCancel(dialog);
        }
    }
}
