// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv1 b;
    public final /* synthetic */ ab7 c;

    public /* synthetic */ av1(qv1 qv1Var, ab7 ab7Var, byte b) {
        this.a = b;
        this.b = qv1Var;
        this.c = ab7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ab7 ab7Var = this.c;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = qv1Var.a;
                gw1Var.h6();
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (gw1Var.a0.getVisibility() != 0 || gw1Var.T.getVisibility() == 0) ? 17 : 16, ab7Var.C0(), null, null, new av1(qv1Var, ab7Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                gw1 gw1Var2 = qv1Var.a;
                gw1Var2.xc = ab7Var.f1();
                gw1Var2.yc = 0;
                break;
            default:
                gw1 gw1Var3 = qv1Var.a;
                if (gw1Var3.q5()) {
                    oga b2 = oga.b(ab7Var.C0(), gw1Var3.l6, gw1Var3.F5, gw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = gw1Var3.W6();
                    gw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
