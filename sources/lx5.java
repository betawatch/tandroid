// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ lx5(wx5 wx5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wx5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (wx5Var.Q) {
                    wx5Var.v();
                    break;
                }
                break;
            case 1:
                wx5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -wx5Var.R;
                    wx5Var.R = i;
                    pm.F3(i, view, null);
                    dy0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (wx5Var.Q) {
                    wx5Var.v();
                    break;
                }
                break;
            case 4:
                runnable.run();
                if (wx5Var.Q) {
                    wx5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (wx5Var.Q) {
                    wx5Var.v();
                    break;
                }
                break;
        }
    }
}
