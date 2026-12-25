// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d76 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ s66(d76 d76Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = d76Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (d76Var.Q) {
                    d76Var.v();
                    break;
                }
                break;
            case 1:
                d76Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -d76Var.R;
                    d76Var.R = i;
                    cn.E3(i, view, null);
                    sz0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (d76Var.Q) {
                    d76Var.v();
                    break;
                }
                break;
            case 4:
                runnable.run();
                if (d76Var.Q) {
                    d76Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (d76Var.Q) {
                    d76Var.v();
                    break;
                }
                break;
        }
    }
}
