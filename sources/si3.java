// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ si3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.X3();
                break;
            case 1:
                if (sl3Var.Y3 != null) {
                    sl3Var.getMessagesController().w4(0L, sl3Var.Y3);
                    sl3Var.Y3 = null;
                    sl3Var.g5();
                    break;
                }
                break;
            case 2:
                sl3Var.A3(true);
                break;
            default:
                sl3Var.A3(true);
                break;
        }
    }
}
