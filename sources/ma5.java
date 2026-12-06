// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td5 b;

    public /* synthetic */ ma5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (td5Var.n2 && (S instanceof gw1)) {
                    ((gw1) S).ia(true, true);
                    break;
                }
                break;
            case 1:
                td5Var.dismiss();
                break;
            case 2:
                td5Var.g2 = null;
                break;
            default:
                td5Var.u3 = null;
                break;
        }
    }
}
