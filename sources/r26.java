// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v26 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r26(v26 v26Var, boolean z, byte b) {
        this.a = b;
        this.b = v26Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        v26 v26Var = this.b;
        switch (b) {
            case 0:
                v26.z0(v26Var.getContext(), v26Var.j1, v26Var.o1, z);
                break;
            default:
                v26.z0(v26Var.getContext(), v26Var.j1, v26Var.o1, z);
                break;
        }
    }
}
