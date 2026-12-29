// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aj3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ dj3 a;

    public aj3(dj3 dj3Var) {
        this.a = dj3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dj3 dj3Var = this.a;
        Dialog dialog = dj3Var.z0;
        if (dialog != null) {
            dj3Var.onCancel(dialog);
        }
    }
}
