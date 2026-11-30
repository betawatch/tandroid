// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gx5(kx5 kx5Var, boolean z, byte b) {
        this.a = b;
        this.b = kx5Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        kx5 kx5Var = this.b;
        switch (b) {
            case 0:
                kx5.F0(kx5Var.getContext(), kx5Var.n1, kx5Var.s1, z);
                break;
            default:
                kx5.F0(kx5Var.getContext(), kx5Var.n1, kx5Var.s1, z);
                break;
        }
    }
}
