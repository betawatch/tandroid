// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ mn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                it1 it1Var = zw1Var.p2;
                if (it1Var != null) {
                    it1Var.c(false);
                    break;
                }
                break;
            case 1:
                zw1Var.H9();
                break;
            case 2:
                zw1Var.E6(false, true, 0.0f);
                break;
            case 3:
                zw1Var.E6(false, true, 0.0f);
                break;
            case 4:
                zw1Var.E6(false, true, 0.0f);
                break;
            case 5:
                zw1Var.E6(false, true, 0.0f);
                break;
            case 6:
                zw1Var.E6(false, true, 0.0f);
                break;
            case 7:
                zw1Var.Lc = null;
                break;
            default:
                zw1Var.E6(false, true, 0.0f);
                break;
        }
    }
}
