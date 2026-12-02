// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c06 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ c06(g06 g06Var, boolean z, byte b) {
        this.a = b;
        this.b = g06Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        g06 g06Var = this.b;
        switch (b) {
            case 0:
                g06.z0(g06Var.getContext(), g06Var.j1, g06Var.o1, z);
                break;
            default:
                g06.z0(g06Var.getContext(), g06Var.j1, g06Var.o1, z);
                break;
        }
    }
}
