// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ um1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                ns1 ns1Var = yv1Var.q2;
                if (ns1Var != null) {
                    ns1Var.c(false);
                    break;
                }
                break;
            case 1:
                yv1Var.O9();
                break;
            case 2:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 3:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 4:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 5:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 6:
                yv1Var.F6(false, true, 0.0f);
                break;
            case 7:
                yv1Var.Qc = null;
                break;
            default:
                yv1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
