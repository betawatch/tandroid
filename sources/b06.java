// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b06 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b06(f06 f06Var, boolean z, byte b) {
        this.a = b;
        this.b = f06Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        f06 f06Var = this.b;
        switch (b) {
            case 0:
                f06.z0(f06Var.getContext(), f06Var.j1, f06Var.o1, z);
                break;
            default:
                f06.z0(f06Var.getContext(), f06Var.j1, f06Var.o1, z);
                break;
        }
    }
}
