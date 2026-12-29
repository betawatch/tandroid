// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ ek3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.f4();
                break;
            case 1:
                if (an3Var.b4 != null) {
                    an3Var.getMessagesController().A4(0L, an3Var.b4);
                    an3Var.b4 = null;
                    an3Var.o5();
                    break;
                }
                break;
            case 2:
                an3Var.H3(true);
                break;
            default:
                an3Var.H3(true);
                break;
        }
    }
}
