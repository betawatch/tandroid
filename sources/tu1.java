// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv1 b;
    public final /* synthetic */ fc7 c;

    public /* synthetic */ tu1(jv1 jv1Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = jv1Var;
        this.c = fc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fc7 fc7Var = this.c;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = jv1Var.a;
                zv1Var.h6();
                UndoView undoView = zv1Var.O3;
                if (undoView != null) {
                    undoView.k(0L, (zv1Var.b0.getVisibility() != 0 || zv1Var.U.getVisibility() == 0) ? 17 : 16, fc7Var.F0(), null, null, new tu1(jv1Var, fc7Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                zv1 zv1Var2 = jv1Var.a;
                zv1Var2.Ac = fc7Var.i1();
                zv1Var2.Bc = 0;
                break;
            default:
                zv1 zv1Var3 = jv1Var.a;
                if (zv1Var3.q5()) {
                    nia b2 = nia.b(fc7Var.F0(), zv1Var3.m6, zv1Var3.G5, zv1Var3.n4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = zv1Var3.W6();
                    zv1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
