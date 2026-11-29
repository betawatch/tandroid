// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ by5(fy5 fy5Var, boolean z, byte b) {
        this.a = b;
        this.b = fy5Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        fy5 fy5Var = this.b;
        switch (b) {
            case 0:
                fy5.F0(fy5Var.getContext(), fy5Var.n1, fy5Var.s1, z);
                break;
            default:
                fy5.F0(fy5Var.getContext(), fy5Var.n1, fy5Var.s1, z);
                break;
        }
    }
}
