// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ gy5(sy5 sy5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = sy5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        sy5 sy5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (sy5Var.Q) {
                    sy5Var.v();
                    break;
                }
                break;
            case 1:
                sy5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -sy5Var.R;
                    sy5Var.R = i;
                    ul.C3(i, view, null);
                    by0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (sy5Var.Q) {
                    sy5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (sy5Var.Q) {
                    sy5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (sy5Var.Q) {
                    sy5Var.v();
                    break;
                }
                break;
        }
    }
}
