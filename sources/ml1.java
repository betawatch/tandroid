// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                cv1Var.C9();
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
                cv1Var.zc = null;
                break;
            default:
                cv1Var.x6(false, true, 0.0f);
                break;
        }
    }
}
