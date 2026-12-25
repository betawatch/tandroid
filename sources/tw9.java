// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tw9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h01 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tw9(h01 h01Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = h01Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                h01Var.dismiss();
                runnable.run();
                break;
            case 1:
                h01Var.dismiss();
                runnable.run();
                break;
            default:
                h01Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
