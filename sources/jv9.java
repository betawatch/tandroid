// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;

    public /* synthetic */ jv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.K0 = null;
                break;
            default:
                yv9Var.dismiss();
                break;
        }
    }
}
