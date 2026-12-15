// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ oj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.Y3();
                break;
            case 1:
                if (nm3Var.Y3 != null) {
                    nm3Var.getMessagesController().w4(0L, nm3Var.Y3);
                    nm3Var.Y3 = null;
                    nm3Var.h5();
                    break;
                }
                break;
            case 2:
                nm3Var.A3(true);
                break;
            default:
                nm3Var.A3(true);
                break;
        }
    }
}
