// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ ch3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.W3();
                break;
            case 1:
                if (dk3Var.Y3 != null) {
                    dk3Var.getMessagesController().v4(0L, dk3Var.Y3);
                    dk3Var.Y3 = null;
                    dk3Var.f5();
                    break;
                }
                break;
            case 2:
                dk3Var.z3(true);
                break;
            default:
                dk3Var.z3(true);
                break;
        }
    }
}
