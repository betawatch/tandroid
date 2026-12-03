// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz3 b;
    public final /* synthetic */ el6 c;

    public /* synthetic */ pl6(byte b, nz3 nz3Var, el6 el6Var) {
        this.a = b;
        this.b = nz3Var;
        this.c = el6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        el6 el6Var = this.c;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                int i = el6.G;
                el6Var.a();
                ol.e3(new pl6((byte) 1, nz3Var, el6Var), 150L);
                break;
            default:
                ql6 ql6Var = (ql6) nz3Var.b;
                ql6Var.h(null);
                RadialProgressView radialProgressView = ql6Var.h0.O.d;
                RadialProgressView radialProgressView2 = el6Var.h.d;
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
