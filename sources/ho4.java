// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ho4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo4 b;

    public /* synthetic */ ho4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jo4 jo4Var = this.b;
        switch (b) {
            case 0:
                View view = jo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    io4 io4Var = jo4Var.s;
                    io4Var.getClass();
                    System.currentTimeMillis();
                    io4Var.c = false;
                    jo4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = jo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    io4 io4Var2 = jo4Var.s;
                    io4Var2.b = false;
                    io4Var2.a();
                    break;
                }
                break;
        }
    }
}
