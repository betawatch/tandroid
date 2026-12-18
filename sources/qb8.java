// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic8 b;

    public /* synthetic */ qb8(ic8 ic8Var, byte b) {
        this.a = b;
        this.b = ic8Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.s0(false);
                break;
            default:
                ic8Var.s0(false);
                break;
        }
    }
}
