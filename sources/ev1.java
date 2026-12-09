// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv1 b;
    public final /* synthetic */ pa7 c;

    public /* synthetic */ ev1(uv1 uv1Var, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = uv1Var;
        this.c = pa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa7 pa7Var = this.c;
        uv1 uv1Var = this.b;
        switch (b) {
            case 0:
                kw1 kw1Var = uv1Var.a;
                kw1Var.i6();
                UndoView undoView = kw1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (kw1Var.a0.getVisibility() != 0 || kw1Var.T.getVisibility() == 0) ? 17 : 16, pa7Var.C0(), null, null, new ev1(uv1Var, pa7Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                kw1 kw1Var2 = uv1Var.a;
                kw1Var2.uc = pa7Var.f1();
                kw1Var2.vc = 0;
                break;
            default:
                kw1 kw1Var3 = uv1Var.a;
                if (kw1Var3.r5()) {
                    ofa b2 = ofa.b(pa7Var.C0(), kw1Var3.l6, kw1Var3.F5, kw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = kw1Var3.X6();
                    kw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
