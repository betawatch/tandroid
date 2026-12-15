// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd3 b;
    public final /* synthetic */ xn6 c;

    public /* synthetic */ go6(byte b, pd3 pd3Var, xn6 xn6Var) {
        this.a = b;
        this.b = pd3Var;
        this.c = xn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xn6 xn6Var = this.c;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                int i = xn6.G;
                xn6Var.a();
                bm.g3(new go6((byte) 1, pd3Var, xn6Var), 150L);
                break;
            default:
                ho6 ho6Var = (ho6) pd3Var.b;
                ho6Var.h(null);
                RadialProgressView radialProgressView = ho6Var.h0.O.d;
                RadialProgressView radialProgressView2 = xn6Var.h.d;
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
