// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g58 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;

    public /* synthetic */ g58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.s0(false);
                break;
            default:
                y58Var.s0(false);
                break;
        }
    }
}
