// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd5 b;

    public /* synthetic */ nb5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (rd5Var.q2 && (T instanceof wu1)) {
                    ((wu1) T).ta(true, true);
                    break;
                }
                break;
            case 1:
                rd5Var.dismiss();
                break;
            case 2:
                rd5Var.j2 = null;
                break;
            default:
                rd5Var.x3 = null;
                break;
        }
    }
}
