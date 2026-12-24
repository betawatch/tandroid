// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;

    public /* synthetic */ in3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.f4();
                break;
            case 1:
                if (gq3Var.b4 != null) {
                    gq3Var.getMessagesController().A4(0L, gq3Var.b4);
                    gq3Var.b4 = null;
                    gq3Var.o5();
                    break;
                }
                break;
            case 2:
                gq3Var.H3(true);
                break;
            default:
                gq3Var.H3(true);
                break;
        }
    }
}
