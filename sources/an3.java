// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ an3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                yp3Var.f4();
                break;
            case 1:
                if (yp3Var.b4 != null) {
                    yp3Var.getMessagesController().C4(0L, yp3Var.b4);
                    yp3Var.b4 = null;
                    yp3Var.o5();
                    break;
                }
                break;
            case 2:
                yp3Var.H3(true);
                break;
            default:
                yp3Var.H3(true);
                break;
        }
    }
}
