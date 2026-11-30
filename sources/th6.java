// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh6 b;

    public /* synthetic */ th6(yh6 yh6Var, byte b) {
        this.a = b;
        this.b = yh6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yh6 yh6Var = this.b;
        switch (b) {
            case 0:
                yh6Var.v0.finishFragment();
                break;
            default:
                yh6Var.v0.finishFragment();
                break;
        }
    }
}
