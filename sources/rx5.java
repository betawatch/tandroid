// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ rx5(by5 by5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = by5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        by5 by5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (by5Var.O) {
                    by5Var.v();
                    break;
                }
                break;
            case 1:
                by5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -by5Var.P;
                    by5Var.P = i;
                    ol.B3(i, view, null);
                    vx0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (by5Var.O) {
                    by5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (by5Var.O) {
                    by5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (by5Var.O) {
                    by5Var.v();
                    break;
                }
                break;
        }
    }
}
