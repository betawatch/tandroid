// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ rm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                qs1 qs1Var = gw1Var.m2;
                if (qs1Var != null) {
                    qs1Var.c(false);
                    break;
                }
                break;
            case 1:
                gw1Var.A9();
                break;
            case 2:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 3:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 4:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 5:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 6:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 7:
                gw1Var.Hc = null;
                break;
            default:
                gw1Var.x6(false, true, 0.0f);
                break;
        }
    }
}
