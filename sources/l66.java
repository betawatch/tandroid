// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w66 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ l66(w66 w66Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = w66Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        w66 w66Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (w66Var.Q) {
                    w66Var.v();
                    break;
                }
                break;
            case 1:
                w66Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -w66Var.R;
                    w66Var.R = i;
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
                if (w66Var.Q) {
                    w66Var.v();
                    break;
                }
                break;
            case 4:
                runnable.run();
                if (w66Var.Q) {
                    w66Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (w66Var.Q) {
                    w66Var.v();
                    break;
                }
                break;
        }
    }
}
