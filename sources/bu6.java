// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu6 b;

    public /* synthetic */ bu6(fu6 fu6Var, byte b) {
        this.a = b;
        this.b = fu6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                fu6Var.y0.finishFragment();
                break;
            case 1:
                fu6Var.y0.finishFragment();
                break;
            case 2:
                fu6Var.y0.finishFragment();
                break;
            default:
                fu6Var.y0.finishFragment();
                break;
        }
    }
}
