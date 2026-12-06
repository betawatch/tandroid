// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class do4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo4 b;

    public /* synthetic */ do4(fo4 fo4Var, byte b) {
        this.a = b;
        this.b = fo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo4 fo4Var = this.b;
        switch (b) {
            case 0:
                View view = fo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    eo4 eo4Var = fo4Var.s;
                    eo4Var.getClass();
                    System.currentTimeMillis();
                    eo4Var.c = false;
                    fo4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = fo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    eo4 eo4Var2 = fo4Var.s;
                    eo4Var2.b = false;
                    eo4Var2.a();
                    break;
                }
                break;
        }
    }
}
