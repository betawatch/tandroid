// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y66 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ n66(y66 y66Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = y66Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (y66Var.Q) {
                    y66Var.v();
                    break;
                }
                break;
            case 1:
                y66Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -y66Var.R;
                    y66Var.R = i;
                    an.F3(i, view, null);
                    oz0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (y66Var.Q) {
                    y66Var.v();
                    break;
                }
                break;
            case 4:
                runnable.run();
                if (y66Var.Q) {
                    y66Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (y66Var.Q) {
                    y66Var.v();
                    break;
                }
                break;
        }
    }
}
