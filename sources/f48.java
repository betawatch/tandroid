// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f48 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y48 b;

    public /* synthetic */ f48(y48 y48Var, byte b) {
        this.a = b;
        this.b = y48Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.s0(false);
                break;
            default:
                y48Var.s0(false);
                break;
        }
    }
}
