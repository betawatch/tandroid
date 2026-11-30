// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ jy5(ny5 ny5Var, boolean z, byte b) {
        this.a = b;
        this.b = ny5Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                ny5.F0(ny5Var.getContext(), ny5Var.n1, ny5Var.s1, z);
                break;
            default:
                ny5.F0(ny5Var.getContext(), ny5Var.n1, ny5Var.s1, z);
                break;
        }
    }
}
