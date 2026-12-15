// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t26 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ p26(t26 t26Var, boolean z, byte b) {
        this.a = b;
        this.b = t26Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                t26.z0(t26Var.getContext(), t26Var.j1, t26Var.o1, z);
                break;
            default:
                t26.z0(t26Var.getContext(), t26Var.j1, t26Var.o1, z);
                break;
        }
    }
}
