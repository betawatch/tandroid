// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a58 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s58 b;

    public /* synthetic */ a58(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.s0(false);
                break;
            default:
                s58Var.s0(false);
                break;
        }
    }
}
