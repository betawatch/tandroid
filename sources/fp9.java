// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ fp9(cq9 cq9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                View J1 = cq9Var.J1(wl0Var);
                if (J1 instanceof xt9) {
                    xt9 xt9Var = (xt9) J1;
                    xt9Var.A();
                    xt9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                cq9Var.g3(wl0Var);
                break;
            case 2:
                cq9Var.g3(wl0Var);
                break;
            case 3:
                cq9Var.h3(wl0Var);
                break;
            case 4:
                cq9Var.g3(wl0Var);
                break;
            default:
                cq9Var.g3(wl0Var);
                break;
        }
    }
}
