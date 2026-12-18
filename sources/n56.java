// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n56 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y56 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ n56(y56 y56Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = y56Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (y56Var.Q) {
                    y56Var.v();
                    break;
                }
                break;
            case 1:
                y56Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -y56Var.R;
                    y56Var.R = i;
                    cm.D3(i, view, null);
                    uy0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (y56Var.Q) {
                    y56Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (y56Var.Q) {
                    y56Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (y56Var.Q) {
                    y56Var.v();
                    break;
                }
                break;
        }
    }
}
