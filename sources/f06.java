// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q06 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ f06(q06 q06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = q06Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (q06Var.Q) {
                    q06Var.v();
                    break;
                }
                break;
            case 1:
                q06Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -q06Var.R;
                    q06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (q06Var.Q) {
                    q06Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (q06Var.Q) {
                    q06Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (q06Var.Q) {
                    q06Var.v();
                    break;
                }
                break;
        }
    }
}
