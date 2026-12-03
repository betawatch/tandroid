// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un4 b;

    public /* synthetic */ sn4(un4 un4Var, byte b) {
        this.a = b;
        this.b = un4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        un4 un4Var = this.b;
        switch (b) {
            case 0:
                View view = un4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    tn4 tn4Var = un4Var.s;
                    tn4Var.getClass();
                    System.currentTimeMillis();
                    tn4Var.c = false;
                    un4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = un4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    tn4 tn4Var2 = un4Var.s;
                    tn4Var2.b = false;
                    tn4Var2.a();
                    break;
                }
                break;
        }
    }
}
