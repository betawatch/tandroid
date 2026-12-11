// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ cj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Y3();
                break;
            case 1:
                if (am3Var.Y3 != null) {
                    am3Var.getMessagesController().w4(0L, am3Var.Y3);
                    am3Var.Y3 = null;
                    am3Var.h5();
                    break;
                }
                break;
            case 2:
                am3Var.A3(true);
                break;
            default:
                am3Var.A3(true);
                break;
        }
    }
}
