// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ho9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ho9(dz0 dz0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = dz0Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                dz0Var.dismiss();
                runnable.run();
                break;
            case 1:
                dz0Var.dismiss();
                runnable.run();
                break;
            default:
                dz0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
