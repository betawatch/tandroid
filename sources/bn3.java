// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ bn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.f4();
                break;
            case 1:
                if (zp3Var.b4 != null) {
                    zp3Var.getMessagesController().C4(0L, zp3Var.b4);
                    zp3Var.b4 = null;
                    zp3Var.o5();
                    break;
                }
                break;
            case 2:
                zp3Var.H3(true);
                break;
            default:
                zp3Var.H3(true);
                break;
        }
    }
}
