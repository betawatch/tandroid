// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class em4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm4 b;

    public /* synthetic */ em4(gm4 gm4Var, byte b) {
        this.a = b;
        this.b = gm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gm4 gm4Var = this.b;
        switch (b) {
            case 0:
                View view = gm4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    fm4 fm4Var = gm4Var.s;
                    fm4Var.getClass();
                    System.currentTimeMillis();
                    fm4Var.c = false;
                    gm4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = gm4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    fm4 fm4Var2 = gm4Var.s;
                    fm4Var2.b = false;
                    fm4Var2.a();
                    break;
                }
                break;
        }
    }
}
