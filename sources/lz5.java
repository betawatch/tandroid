// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ lz5(wz5 wz5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wz5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (wz5Var.Q) {
                    wz5Var.v();
                    break;
                }
                break;
            case 1:
                wz5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -wz5Var.R;
                    wz5Var.R = i;
                    bm.D3(i, view, null);
                    gy0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (wz5Var.Q) {
                    wz5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (wz5Var.Q) {
                    wz5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (wz5Var.Q) {
                    wz5Var.v();
                    break;
                }
                break;
        }
    }
}
