// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ ri3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.X3();
                break;
            case 1:
                if (rl3Var.Y3 != null) {
                    rl3Var.getMessagesController().u4(0L, rl3Var.Y3);
                    rl3Var.Y3 = null;
                    rl3Var.g5();
                    break;
                }
                break;
            case 2:
                rl3Var.A3(true);
                break;
            default:
                rl3Var.A3(true);
                break;
        }
    }
}
