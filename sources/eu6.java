// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;

    public /* synthetic */ eu6(iu6 iu6Var, byte b) {
        this.a = b;
        this.b = iu6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.y0.finishFragment();
                break;
            case 1:
                iu6Var.y0.finishFragment();
                break;
            case 2:
                iu6Var.y0.finishFragment();
                break;
            default:
                iu6Var.y0.finishFragment();
                break;
        }
    }
}
