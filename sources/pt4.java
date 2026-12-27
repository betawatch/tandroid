// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt4 b;

    public /* synthetic */ pt4(rt4 rt4Var, byte b) {
        this.a = b;
        this.b = rt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rt4 rt4Var = this.b;
        switch (b) {
            case 0:
                View view = rt4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    qt4 qt4Var = rt4Var.s;
                    qt4Var.getClass();
                    System.currentTimeMillis();
                    qt4Var.c = false;
                    rt4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = rt4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    qt4 qt4Var2 = rt4Var.s;
                    qt4Var2.b = false;
                    qt4Var2.a();
                    break;
                }
                break;
        }
    }
}
