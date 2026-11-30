// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ ml1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                jr1 jr1Var = cv1Var.m2;
                if (jr1Var != null) {
                    jr1Var.c(false);
                    break;
                }
                break;
            case 1:
                cv1Var.D9();
                break;
            case 2:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 3:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 4:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 5:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 6:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 7:
                cv1Var.wc = null;
                break;
            default:
                cv1Var.x6(false, true, 0.0f);
                break;
        }
    }
}
