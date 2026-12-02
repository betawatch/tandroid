// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ hz5(lz5 lz5Var, boolean z, byte b) {
        this.a = b;
        this.b = lz5Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        lz5 lz5Var = this.b;
        switch (b) {
            case 0:
                lz5.z0(lz5Var.getContext(), lz5Var.j1, lz5Var.o1, z);
                break;
            default:
                lz5.z0(lz5Var.getContext(), lz5Var.j1, lz5Var.o1, z);
                break;
        }
    }
}
