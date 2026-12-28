// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c36 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g36 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ c36(g36 g36Var, boolean z, byte b) {
        this.a = b;
        this.b = g36Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        g36 g36Var = this.b;
        switch (b) {
            case 0:
                g36.A0(g36Var.getContext(), g36Var.m1, g36Var.r1, z);
                break;
            default:
                g36.A0(g36Var.getContext(), g36Var.m1, g36Var.r1, z);
                break;
        }
    }
}
