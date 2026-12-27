// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ac8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;

    public /* synthetic */ ac8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.s0(false);
                break;
            default:
                sc8Var.s0(false);
                break;
        }
    }
}
