// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ rv5(bw5 bw5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = bw5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        bw5 bw5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (bw5Var.J) {
                    bw5Var.u();
                    break;
                }
                break;
            case 1:
                bw5Var.u();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -bw5Var.K;
                    bw5Var.K = i;
                    hm.A3(i, view, null);
                    xx0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (bw5Var.J) {
                    bw5Var.u();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (bw5Var.J) {
                    bw5Var.u();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (bw5Var.J) {
                    bw5Var.u();
                    break;
                }
                break;
        }
    }
}
