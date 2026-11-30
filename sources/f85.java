// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f85 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb5 b;

    public /* synthetic */ f85(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (lb5Var.r2 && (S instanceof cv1)) {
                    ((cv1) S).ha(true, true);
                    break;
                }
                break;
            case 1:
                lb5Var.dismiss();
                break;
            case 2:
                lb5Var.k2 = null;
                break;
            default:
                lb5Var.y3 = null;
                break;
        }
    }
}
