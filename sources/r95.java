// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r95 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ r95(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (vb5Var.q2 && (T instanceof ku1)) {
                    ((ku1) T).ta(true, true);
                    break;
                }
                break;
            case 1:
                vb5Var.dismiss();
                break;
            case 2:
                vb5Var.j2 = null;
                break;
            default:
                vb5Var.x3 = null;
                break;
        }
    }
}
