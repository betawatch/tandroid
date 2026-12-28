// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ dk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.f4();
                break;
            case 1:
                if (zm3Var.b4 != null) {
                    zm3Var.getMessagesController().C4(0L, zm3Var.b4);
                    zm3Var.b4 = null;
                    zm3Var.o5();
                    break;
                }
                break;
            case 2:
                zm3Var.H3(true);
                break;
            default:
                zm3Var.H3(true);
                break;
        }
    }
}
