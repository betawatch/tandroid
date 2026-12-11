// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ jz5(uz5 uz5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = uz5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (uz5Var.Q) {
                    uz5Var.v();
                    break;
                }
                break;
            case 1:
                uz5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -uz5Var.R;
                    uz5Var.R = i;
                    am.D3(i, view, null);
                    gy0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (uz5Var.Q) {
                    uz5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (uz5Var.Q) {
                    uz5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (uz5Var.Q) {
                    uz5Var.v();
                    break;
                }
                break;
        }
    }
}
