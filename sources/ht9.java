// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt9 b;

    public /* synthetic */ ht9(wt9 wt9Var, byte b) {
        this.a = b;
        this.b = wt9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wt9 wt9Var = this.b;
        switch (b) {
            case 0:
                wt9Var.K0 = null;
                break;
            default:
                wt9Var.dismiss();
                break;
        }
    }
}
