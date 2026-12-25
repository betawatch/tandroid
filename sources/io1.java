// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ io1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                du1 du1Var = wx1Var.q2;
                if (du1Var != null) {
                    du1Var.c(false);
                    break;
                }
                break;
            case 1:
                wx1Var.L9();
                break;
            case 2:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 3:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 4:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 5:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 6:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 7:
                wx1Var.Pc = null;
                break;
            default:
                wx1Var.E6(false, true, 0.0f);
                break;
        }
    }
}
