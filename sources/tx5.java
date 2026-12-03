// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tx5(dy5 dy5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = dy5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        dy5 dy5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (dy5Var.O) {
                    dy5Var.v();
                    break;
                }
                break;
            case 1:
                dy5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -dy5Var.P;
                    dy5Var.P = i;
                    pl.C3(i, view, null);
                    wx0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (dy5Var.O) {
                    dy5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (dy5Var.O) {
                    dy5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (dy5Var.O) {
                    dy5Var.v();
                    break;
                }
                break;
        }
    }
}
