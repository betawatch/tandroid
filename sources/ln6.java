// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm4 b;
    public final /* synthetic */ bn6 c;

    public /* synthetic */ ln6(byte b, tm4 tm4Var, bn6 bn6Var) {
        this.a = b;
        this.b = tm4Var;
        this.c = bn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn6 bn6Var = this.c;
        tm4 tm4Var = this.b;
        switch (b) {
            case 0:
                int i = bn6.G;
                bn6Var.a();
                bm.g3(new ln6((byte) 1, tm4Var, bn6Var), 150L);
                break;
            default:
                mn6 mn6Var = (mn6) tm4Var.b;
                mn6Var.h(null);
                RadialProgressView radialProgressView = mn6Var.h0.O.d;
                RadialProgressView radialProgressView2 = bn6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.E = radialProgressView2.E;
                radialProgressView.G = radialProgressView2.G;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.F = radialProgressView2.F;
                radialProgressView.b(85L);
                break;
        }
    }
}
