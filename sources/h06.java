// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s06 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ h06(s06 s06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = s06Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (s06Var.Q) {
                    s06Var.v();
                    break;
                }
                break;
            case 1:
                s06Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -s06Var.R;
                    s06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (s06Var.Q) {
                    s06Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (s06Var.Q) {
                    s06Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (s06Var.Q) {
                    s06Var.v();
                    break;
                }
                break;
        }
    }
}
