// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ ko1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                fu1 fu1Var = yx1Var.q2;
                if (fu1Var != null) {
                    fu1Var.c(false);
                    break;
                }
                break;
            case 1:
                yx1Var.K9();
                break;
            case 2:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 3:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 4:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 5:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 6:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 7:
                yx1Var.Pc = null;
                break;
            default:
                yx1Var.E6(false, true, 0.0f);
                break;
        }
    }
}
