// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cp9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ cp9(vy0 vy0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = vy0Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                vy0Var.dismiss();
                runnable.run();
                break;
            case 1:
                vy0Var.dismiss();
                runnable.run();
                break;
            default:
                vy0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
