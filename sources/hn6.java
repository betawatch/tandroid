// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;

    public /* synthetic */ hn6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                mn6Var.v0.finishFragment();
                break;
            default:
                mn6Var.v0.finishFragment();
                break;
        }
    }
}
