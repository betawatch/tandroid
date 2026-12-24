// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd8 b;

    public /* synthetic */ fd8(xd8 xd8Var, byte b) {
        this.a = b;
        this.b = xd8Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.s0(false);
                break;
            default:
                xd8Var.s0(false);
                break;
        }
    }
}
