// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg5 b;

    public /* synthetic */ cd5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (jg5Var.n2 && (T instanceof zv1)) {
                    ((zv1) T).ha(true, true);
                    break;
                }
                break;
            case 1:
                jg5Var.dismiss();
                break;
            case 2:
                jg5Var.g2 = null;
                break;
            default:
                jg5Var.u3 = null;
                break;
        }
    }
}
