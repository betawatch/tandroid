// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ lm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                hs1 hs1Var = bw1Var.m2;
                if (hs1Var != null) {
                    hs1Var.c(false);
                    break;
                }
                break;
            case 1:
                bw1Var.D9();
                break;
            case 2:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 3:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 4:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 5:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 6:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 7:
                bw1Var.zc = null;
                break;
            default:
                bw1Var.y6(false, true, 0.0f);
                break;
        }
    }
}
