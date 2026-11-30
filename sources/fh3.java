// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ fh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.W3();
                break;
            case 1:
                if (gk3Var.Y3 != null) {
                    gk3Var.getMessagesController().v4(0L, gk3Var.Y3);
                    gk3Var.Y3 = null;
                    gk3Var.f5();
                    break;
                }
                break;
            case 2:
                gk3Var.z3(true);
                break;
            default:
                gk3Var.z3(true);
                break;
        }
    }
}
