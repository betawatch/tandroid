// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn6 b;

    public /* synthetic */ kn6(pn6 pn6Var, byte b) {
        this.a = b;
        this.b = pn6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        pn6 pn6Var = this.b;
        switch (b) {
            case 0:
                pn6Var.v0.finishFragment();
                break;
            default:
                pn6Var.v0.finishFragment();
                break;
        }
    }
}
