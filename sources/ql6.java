// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz3 b;
    public final /* synthetic */ fl6 c;

    public /* synthetic */ ql6(byte b, nz3 nz3Var, fl6 fl6Var) {
        this.a = b;
        this.b = nz3Var;
        this.c = fl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fl6 fl6Var = this.c;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                int i = fl6.G;
                fl6Var.a();
                ol.e3(new ql6((byte) 1, nz3Var, fl6Var), 150L);
                break;
            default:
                rl6 rl6Var = (rl6) nz3Var.b;
                rl6Var.h(null);
                RadialProgressView radialProgressView = rl6Var.h0.O.d;
                RadialProgressView radialProgressView2 = fl6Var.h.d;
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
