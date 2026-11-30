// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm4 b;

    public /* synthetic */ bm4(dm4 dm4Var, byte b) {
        this.a = b;
        this.b = dm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dm4 dm4Var = this.b;
        switch (b) {
            case 0:
                View view = dm4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    cm4 cm4Var = dm4Var.s;
                    cm4Var.getClass();
                    System.currentTimeMillis();
                    cm4Var.c = false;
                    dm4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = dm4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    cm4 cm4Var2 = dm4Var.s;
                    cm4Var2.b = false;
                    cm4Var2.a();
                    break;
                }
                break;
        }
    }
}
