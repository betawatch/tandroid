// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ eo1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                yt1 yt1Var = rx1Var.q2;
                if (yt1Var != null) {
                    yt1Var.c(false);
                    break;
                }
                break;
            case 1:
                rx1Var.O9();
                break;
            case 2:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 3:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 4:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 5:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 6:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 7:
                rx1Var.Qc = null;
                break;
            default:
                rx1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
