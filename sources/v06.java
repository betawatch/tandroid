// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g16 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ v06(g16 g16Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = g16Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
            case 1:
                g16Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -g16Var.R;
                    g16Var.R = i;
                    nm.F3(i, view, null);
                    oy0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
            case 4:
                runnable.run();
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
        }
    }
}
