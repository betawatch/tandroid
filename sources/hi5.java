// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl5 b;

    public /* synthetic */ hi5(nl5 nl5Var, byte b) {
        this.a = b;
        this.b = nl5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nl5 nl5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (nl5Var.q2 && (T instanceof qx1)) {
                    ((qx1) T).ta(true, true);
                    break;
                }
                break;
            case 1:
                nl5Var.dismiss();
                break;
            case 2:
                nl5Var.j2 = null;
                break;
            default:
                nl5Var.x3 = null;
                break;
        }
    }
}
