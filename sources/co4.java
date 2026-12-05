// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class co4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo4 b;

    public /* synthetic */ co4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                View view = eo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    do4 do4Var = eo4Var.s;
                    do4Var.getClass();
                    System.currentTimeMillis();
                    do4Var.c = false;
                    eo4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = eo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    do4 do4Var2 = eo4Var.s;
                    do4Var2.b = false;
                    do4Var2.a();
                    break;
                }
                break;
        }
    }
}
