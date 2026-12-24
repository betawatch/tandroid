// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ si5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (yl5Var.q2 && (T instanceof yx1)) {
                    ((yx1) T).pa(true, true);
                    break;
                }
                break;
            case 1:
                yl5Var.dismiss();
                break;
            case 2:
                yl5Var.j2 = null;
                break;
            default:
                yl5Var.x3 = null;
                break;
        }
    }
}
