// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ nm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                js1 js1Var = zv1Var.n2;
                if (js1Var != null) {
                    js1Var.c(false);
                    break;
                }
                break;
            case 1:
                zv1Var.C9();
                break;
            case 2:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 3:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 4:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 5:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 6:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 7:
                zv1Var.Kc = null;
                break;
            default:
                zv1Var.x6(false, true, 0.0f);
                break;
        }
    }
}
