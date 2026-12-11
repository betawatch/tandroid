// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t16 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x16 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ t16(x16 x16Var, boolean z, byte b) {
        this.a = b;
        this.b = x16Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        x16 x16Var = this.b;
        switch (b) {
            case 0:
                x16.z0(x16Var.getContext(), x16Var.j1, x16Var.o1, z);
                break;
            default:
                x16.z0(x16Var.getContext(), x16Var.j1, x16Var.o1, z);
                break;
        }
    }
}
