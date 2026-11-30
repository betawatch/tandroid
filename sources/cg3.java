// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cg3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ fg3 a;

    public cg3(fg3 fg3Var) {
        this.a = fg3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        fg3 fg3Var = this.a;
        Dialog dialog = fg3Var.w0;
        if (dialog != null) {
            fg3Var.onCancel(dialog);
        }
    }
}
