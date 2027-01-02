// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ ul1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                kr1 kr1Var = ku1Var.q2;
                if (kr1Var != null) {
                    kr1Var.c(false);
                    break;
                }
                break;
            case 1:
                ku1Var.O9();
                break;
            case 2:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 3:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 4:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 5:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 6:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 7:
                ku1Var.Qc = null;
                break;
            default:
                ku1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
