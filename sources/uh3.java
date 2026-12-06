// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uh3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ xh3 a;

    public uh3(xh3 xh3Var) {
        this.a = xh3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        xh3 xh3Var = this.a;
        Dialog dialog = xh3Var.w0;
        if (dialog != null) {
            xh3Var.onCancel(dialog);
        }
    }
}
