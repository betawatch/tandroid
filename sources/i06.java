// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t06 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ i06(t06 t06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = t06Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (t06Var.Q) {
                    t06Var.v();
                    break;
                }
                break;
            case 1:
                t06Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -t06Var.R;
                    t06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (t06Var.Q) {
                    t06Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (t06Var.Q) {
                    t06Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (t06Var.Q) {
                    t06Var.v();
                    break;
                }
                break;
        }
    }
}
