// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mx9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ mx9(d01 d01Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = d01Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.dismiss();
                runnable.run();
                break;
            case 1:
                d01Var.dismiss();
                runnable.run();
                break;
            default:
                d01Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
