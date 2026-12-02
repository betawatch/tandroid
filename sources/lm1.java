// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
