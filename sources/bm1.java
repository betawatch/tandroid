// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ bm1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                sr1 sr1Var = wu1Var.q2;
                if (sr1Var != null) {
                    sr1Var.c(false);
                    break;
                }
                break;
            case 1:
                wu1Var.O9();
                break;
            case 2:
                wu1Var.F6(false, true, 0.0f);
                break;
            case 3:
                wu1Var.F6(false, true, 0.0f);
                break;
            case 4:
                wu1Var.F6(false, true, 0.0f);
                break;
            case 5:
                wu1Var.F6(false, true, 0.0f);
                break;
            case 6:
                wu1Var.F6(false, true, 0.0f);
                break;
            case 7:
                wu1Var.Qc = null;
                break;
            default:
                wu1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
