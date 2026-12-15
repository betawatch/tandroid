// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w26 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s26(w26 w26Var, boolean z, byte b) {
        this.a = b;
        this.b = w26Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        w26 w26Var = this.b;
        switch (b) {
            case 0:
                w26.z0(w26Var.getContext(), w26Var.j1, w26Var.o1, z);
                break;
            default:
                w26.z0(w26Var.getContext(), w26Var.j1, w26Var.o1, z);
                break;
        }
    }
}
