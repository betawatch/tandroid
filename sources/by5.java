// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ by5(ny5 ny5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ny5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (ny5Var.P) {
                    ny5Var.v();
                    break;
                }
                break;
            case 1:
                ny5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -ny5Var.Q;
                    ny5Var.Q = i;
                    pl.C3(i, view, null);
                    wx0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (ny5Var.P) {
                    ny5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (ny5Var.P) {
                    ny5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (ny5Var.P) {
                    ny5Var.v();
                    break;
                }
                break;
        }
    }
}
