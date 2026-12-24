// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                    bm.E3(i, view, null);
                    cy0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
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
