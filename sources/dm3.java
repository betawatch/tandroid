// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ dm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.f4();
                break;
            case 1:
                if (bp3Var.b4 != null) {
                    bp3Var.getMessagesController().w4(0L, bp3Var.b4);
                    bp3Var.b4 = null;
                    bp3Var.o5();
                    break;
                }
                break;
            case 2:
                bp3Var.H3(true);
                break;
            default:
                bp3Var.H3(true);
                break;
        }
    }
}
