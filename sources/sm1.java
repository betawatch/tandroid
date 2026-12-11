// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ sm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                qs1 qs1Var = hw1Var.m2;
                if (qs1Var != null) {
                    qs1Var.c(false);
                    break;
                }
                break;
            case 1:
                hw1Var.E9();
                break;
            case 2:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 3:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 4:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 5:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 6:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 7:
                hw1Var.Ic = null;
                break;
            default:
                hw1Var.z6(false, true, 0.0f);
                break;
        }
    }
}
