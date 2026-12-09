// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class io4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko4 b;

    public /* synthetic */ io4(ko4 ko4Var, byte b) {
        this.a = b;
        this.b = ko4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ko4 ko4Var = this.b;
        switch (b) {
            case 0:
                View view = ko4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    jo4 jo4Var = ko4Var.s;
                    jo4Var.getClass();
                    System.currentTimeMillis();
                    jo4Var.c = false;
                    ko4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = ko4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    jo4 jo4Var2 = ko4Var.s;
                    jo4Var2.b = false;
                    jo4Var2.a();
                    break;
                }
                break;
        }
    }
}
