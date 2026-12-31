// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in4 b;

    public /* synthetic */ gn4(in4 in4Var, byte b) {
        this.a = b;
        this.b = in4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        in4 in4Var = this.b;
        switch (b) {
            case 0:
                View view = in4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    hn4 hn4Var = in4Var.s;
                    hn4Var.getClass();
                    System.currentTimeMillis();
                    hn4Var.c = false;
                    in4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = in4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    hn4 hn4Var2 = in4Var.s;
                    hn4Var2.b = false;
                    hn4Var2.a();
                    break;
                }
                break;
        }
    }
}
