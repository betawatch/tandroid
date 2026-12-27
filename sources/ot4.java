// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ot4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt4 b;

    public /* synthetic */ ot4(qt4 qt4Var, byte b) {
        this.a = b;
        this.b = qt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt4 qt4Var = this.b;
        switch (b) {
            case 0:
                View view = qt4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    pt4 pt4Var = qt4Var.s;
                    pt4Var.getClass();
                    System.currentTimeMillis();
                    pt4Var.c = false;
                    qt4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = qt4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    pt4 pt4Var2 = qt4Var.s;
                    pt4Var2.b = false;
                    pt4Var2.a();
                    break;
                }
                break;
        }
    }
}
