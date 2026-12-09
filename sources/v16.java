// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v16 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z16 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ v16(z16 z16Var, boolean z, byte b) {
        this.a = b;
        this.b = z16Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                z16.z0(z16Var.getContext(), z16Var.j1, z16Var.o1, z);
                break;
            default:
                z16.z0(z16Var.getContext(), z16Var.j1, z16Var.o1, z);
                break;
        }
    }
}
