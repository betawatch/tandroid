// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ gn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.f4();
                break;
            case 1:
                if (eq3Var.b4 != null) {
                    eq3Var.getMessagesController().B4(0L, eq3Var.b4);
                    eq3Var.b4 = null;
                    eq3Var.o5();
                    break;
                }
                break;
            case 2:
                eq3Var.H3(true);
                break;
            default:
                eq3Var.H3(true);
                break;
        }
    }
}
