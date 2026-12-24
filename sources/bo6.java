// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo6 b;

    public /* synthetic */ bo6(fo6 fo6Var, byte b) {
        this.a = b;
        this.b = fo6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        fo6 fo6Var = this.b;
        switch (b) {
            case 0:
                fo6Var.v0.finishFragment();
                break;
            case 1:
                fo6Var.v0.finishFragment();
                break;
            case 2:
                fo6Var.v0.finishFragment();
                break;
            default:
                fo6Var.v0.finishFragment();
                break;
        }
    }
}
