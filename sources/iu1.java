// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu1 b;
    public final /* synthetic */ z77 c;

    public /* synthetic */ iu1(yu1 yu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = yu1Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.c;
        yu1 yu1Var = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = yu1Var.a;
                ov1Var.i6();
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (ov1Var.a0.getVisibility() != 0 || ov1Var.T.getVisibility() == 0) ? 17 : 16, z77Var.C0(), null, null, new iu1(yu1Var, z77Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                ov1 ov1Var2 = yu1Var.a;
                ov1Var2.pc = z77Var.e1();
                ov1Var2.qc = 0;
                break;
            default:
                ov1 ov1Var3 = yu1Var.a;
                if (ov1Var3.r5()) {
                    mca b2 = mca.b(z77Var.C0(), ov1Var3.l6, ov1Var3.F5, ov1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = ov1Var3.X6();
                    ov1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
