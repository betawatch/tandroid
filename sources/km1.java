// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ km1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                hs1 hs1Var = zv1Var.m2;
                if (hs1Var != null) {
                    hs1Var.c(false);
                    break;
                }
                break;
            case 1:
                zv1Var.E9();
                break;
            case 2:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 3:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 4:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 5:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 6:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 7:
                zv1Var.yc = null;
                break;
            default:
                zv1Var.y6(false, true, 0.0f);
                break;
        }
    }
}
