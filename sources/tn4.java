// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vn4 b;

    public /* synthetic */ tn4(vn4 vn4Var, byte b) {
        this.a = b;
        this.b = vn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vn4 vn4Var = this.b;
        switch (b) {
            case 0:
                View view = vn4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    un4 un4Var = vn4Var.s;
                    un4Var.getClass();
                    System.currentTimeMillis();
                    un4Var.c = false;
                    vn4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = vn4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    un4 un4Var2 = vn4Var.s;
                    un4Var2.b = false;
                    un4Var2.a();
                    break;
                }
                break;
        }
    }
}
