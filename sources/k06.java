// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v06 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ k06(v06 v06Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = v06Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (v06Var.Q) {
                    v06Var.v();
                    break;
                }
                break;
            case 1:
                v06Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -v06Var.R;
                    v06Var.R = i;
                    bm.D3(i, view, null);
                    gy0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (v06Var.Q) {
                    v06Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (v06Var.Q) {
                    v06Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (v06Var.Q) {
                    v06Var.v();
                    break;
                }
                break;
        }
    }
}
