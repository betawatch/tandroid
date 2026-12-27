// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ad8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd8 b;

    public /* synthetic */ ad8(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.s0(false);
                break;
            default:
                sd8Var.s0(false);
                break;
        }
    }
}
