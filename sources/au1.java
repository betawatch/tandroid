// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class au1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu1 b;
    public final /* synthetic */ z77 c;

    public /* synthetic */ au1(iu1 iu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = iu1Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.c;
        iu1 iu1Var = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = iu1Var.a;
                wu1Var.o6();
                UndoView undoView = wu1Var.R3;
                if (undoView != null) {
                    undoView.k(0L, (wu1Var.e0.getVisibility() != 0 || wu1Var.X.getVisibility() == 0) ? 17 : 16, z77Var.F0(), null, null, new au1(iu1Var, z77Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                wu1 wu1Var2 = iu1Var.a;
                wu1Var2.Gc = z77Var.j1();
                wu1Var2.Hc = 0;
                break;
            default:
                wu1 wu1Var3 = iu1Var.a;
                if (wu1Var3.y5()) {
                    fba d = fba.d(z77Var.F0(), wu1Var3.q6, wu1Var3.K5, wu1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    d.K = wu1Var3.h7();
                    wu1Var3.getSendMessagesHelper().q0(d);
                    break;
                }
                break;
        }
    }
}
