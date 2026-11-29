// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ ci3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.X3();
                break;
            case 1:
                if (bl3Var.Y3 != null) {
                    bl3Var.getMessagesController().w4(0L, bl3Var.Y3);
                    bl3Var.Y3 = null;
                    bl3Var.g5();
                    break;
                }
                break;
            case 2:
                bl3Var.A3(true);
                break;
            default:
                bl3Var.A3(true);
                break;
        }
    }
}
