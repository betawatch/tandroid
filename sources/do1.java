// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ do1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                xt1 xt1Var = qx1Var.q2;
                if (xt1Var != null) {
                    xt1Var.c(false);
                    break;
                }
                break;
            case 1:
                qx1Var.O9();
                break;
            case 2:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 3:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 4:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 5:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 6:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 7:
                qx1Var.Qc = null;
                break;
            default:
                qx1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
