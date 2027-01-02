// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ kh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.f4();
                break;
            case 1:
                if (dk3Var.b4 != null) {
                    dk3Var.getMessagesController().A4(0L, dk3Var.b4);
                    dk3Var.b4 = null;
                    dk3Var.p5();
                    break;
                }
                break;
            case 2:
                dk3Var.H3(true);
                break;
            default:
                dk3Var.H3(true);
                break;
        }
    }
}
