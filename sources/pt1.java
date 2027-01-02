// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt1 b;
    public final /* synthetic */ n57 c;

    public /* synthetic */ pt1(wt1 wt1Var, n57 n57Var, byte b) {
        this.a = b;
        this.b = wt1Var;
        this.c = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n57 n57Var = this.c;
        wt1 wt1Var = this.b;
        switch (b) {
            case 0:
                ku1 ku1Var = wt1Var.a;
                ku1Var.o6();
                UndoView undoView = ku1Var.R3;
                if (undoView != null) {
                    undoView.k(0L, (ku1Var.e0.getVisibility() != 0 || ku1Var.X.getVisibility() == 0) ? 17 : 16, n57Var.F0(), null, null, new pt1(wt1Var, n57Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                ku1 ku1Var2 = wt1Var.a;
                ku1Var2.Gc = n57Var.j1();
                ku1Var2.Hc = 0;
                break;
            default:
                ku1 ku1Var3 = wt1Var.a;
                if (ku1Var3.y5()) {
                    s6a f = s6a.f(n57Var.F0(), ku1Var3.q6, ku1Var3.K5, ku1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    f.K = ku1Var3.h7();
                    ku1Var3.getSendMessagesHelper().q0(f);
                    break;
                }
                break;
        }
    }
}
