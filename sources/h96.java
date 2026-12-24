// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h96 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l96 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h96(l96 l96Var, boolean z, byte b) {
        this.a = b;
        this.b = l96Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        l96 l96Var = this.b;
        switch (b) {
            case 0:
                l96.A0(l96Var.getContext(), l96Var.m1, l96Var.r1, z);
                break;
            default:
                l96.A0(l96Var.getContext(), l96Var.m1, l96Var.r1, z);
                break;
        }
    }
}
