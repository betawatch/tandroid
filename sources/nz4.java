// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ nz4(rz4 rz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = rz4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.c(runnable);
                break;
            default:
                rz4Var.c(runnable);
                break;
        }
    }
}
