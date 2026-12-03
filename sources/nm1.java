// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ nm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                is1 is1Var = cw1Var.m2;
                if (is1Var != null) {
                    is1Var.c(false);
                    break;
                }
                break;
            case 1:
                cw1Var.D9();
                break;
            case 2:
                cw1Var.y6(false, true, 0.0f);
                break;
            case 3:
                cw1Var.y6(false, true, 0.0f);
                break;
            case 4:
                cw1Var.y6(false, true, 0.0f);
                break;
            case 5:
                cw1Var.y6(false, true, 0.0f);
                break;
            case 6:
                cw1Var.y6(false, true, 0.0f);
                break;
            case 7:
                cw1Var.zc = null;
                break;
            default:
                cw1Var.y6(false, true, 0.0f);
                break;
        }
    }
}
