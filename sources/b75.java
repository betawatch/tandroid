// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b75 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha5 b;

    public /* synthetic */ b75(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (ha5Var.r2 && (S instanceof cv1)) {
                    ((cv1) S).ia(true, true);
                    break;
                }
                break;
            case 1:
                ha5Var.dismiss();
                break;
            case 2:
                ha5Var.k2 = null;
                break;
            default:
                ha5Var.y3 = null;
                break;
        }
    }
}
