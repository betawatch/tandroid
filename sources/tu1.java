// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv1 b;
    public final /* synthetic */ s67 c;

    public /* synthetic */ tu1(jv1 jv1Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = jv1Var;
        this.c = s67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s67 s67Var = this.c;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = jv1Var.a;
                zv1Var.i6();
                UndoView undoView = zv1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (zv1Var.a0.getVisibility() != 0 || zv1Var.T.getVisibility() == 0) ? 17 : 16, s67Var.C0(), null, null, new tu1(jv1Var, s67Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                zv1 zv1Var2 = jv1Var.a;
                zv1Var2.oc = s67Var.e1();
                zv1Var2.pc = 0;
                break;
            default:
                zv1 zv1Var3 = jv1Var.a;
                if (zv1Var3.r5()) {
                    haa b2 = haa.b(s67Var.C0(), zv1Var3.l6, zv1Var3.F5, zv1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = zv1Var3.X6();
                    zv1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
