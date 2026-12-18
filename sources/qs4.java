// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qs4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss4 b;

    public /* synthetic */ qs4(ss4 ss4Var, byte b) {
        this.a = b;
        this.b = ss4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss4 ss4Var = this.b;
        switch (b) {
            case 0:
                View view = ss4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    rs4 rs4Var = ss4Var.s;
                    rs4Var.getClass();
                    System.currentTimeMillis();
                    rs4Var.c = false;
                    ss4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = ss4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    rs4 rs4Var2 = ss4Var.s;
                    rs4Var2.b = false;
                    rs4Var2.a();
                    break;
                }
                break;
        }
    }
}
