// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ pj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.Y3();
                break;
            case 1:
                if (om3Var.Y3 != null) {
                    om3Var.getMessagesController().w4(0L, om3Var.Y3);
                    om3Var.Y3 = null;
                    om3Var.h5();
                    break;
                }
                break;
            case 2:
                om3Var.A3(true);
                break;
            default:
                om3Var.A3(true);
                break;
        }
    }
}
