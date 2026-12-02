// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
