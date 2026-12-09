// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ dj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.X3();
                break;
            case 1:
                if (bm3Var.Y3 != null) {
                    bm3Var.getMessagesController().w4(0L, bm3Var.Y3);
                    bm3Var.Y3 = null;
                    bm3Var.g5();
                    break;
                }
                break;
            case 2:
                bm3Var.z3(true);
                break;
            default:
                bm3Var.z3(true);
                break;
        }
    }
}
