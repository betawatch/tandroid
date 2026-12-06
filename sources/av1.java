// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv1 b;
    public final /* synthetic */ k97 c;

    public /* synthetic */ av1(qv1 qv1Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = qv1Var;
        this.c = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.c;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = qv1Var.a;
                gw1Var.i6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (gw1Var.a0.getVisibility() != 0 || gw1Var.T.getVisibility() == 0) ? 17 : 16, k97Var.C0(), null, null, new av1(qv1Var, k97Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                gw1 gw1Var2 = qv1Var.a;
                gw1Var2.uc = k97Var.f1();
                gw1Var2.vc = 0;
                break;
            default:
                gw1 gw1Var3 = qv1Var.a;
                if (gw1Var3.r5()) {
                    tea b2 = tea.b(k97Var.C0(), gw1Var3.l6, gw1Var3.F5, gw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = gw1Var3.X6();
                    gw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
