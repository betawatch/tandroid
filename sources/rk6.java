// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk6 b;

    public /* synthetic */ rk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                wk6Var.v0.finishFragment();
                break;
            default:
                wk6Var.v0.finishFragment();
                break;
        }
    }
}
