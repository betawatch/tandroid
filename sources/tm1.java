// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ tm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = yv1Var.q2;
                if (ls1Var != null) {
                    ls1Var.c(false);
                    break;
                }
                break;
            case 1:
                yv1Var.O9();
                break;
            case 2:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 3:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 4:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 5:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 6:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 7:
                yv1Var.Qc = null;
                break;
            default:
                yv1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
