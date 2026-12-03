// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk6 b;

    public /* synthetic */ pk6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                uk6Var.v0.finishFragment();
                break;
            default:
                uk6Var.v0.finishFragment();
                break;
        }
    }
}
