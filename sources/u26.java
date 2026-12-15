// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y26 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u26(y26 y26Var, boolean z, byte b) {
        this.a = b;
        this.b = y26Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        y26 y26Var = this.b;
        switch (b) {
            case 0:
                y26.z0(y26Var.getContext(), y26Var.j1, y26Var.o1, z);
                break;
            default:
                y26.z0(y26Var.getContext(), y26Var.j1, y26Var.o1, z);
                break;
        }
    }
}
