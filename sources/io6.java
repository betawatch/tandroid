// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd3 b;
    public final /* synthetic */ zn6 c;

    public /* synthetic */ io6(byte b, pd3 pd3Var, zn6 zn6Var) {
        this.a = b;
        this.b = pd3Var;
        this.c = zn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zn6 zn6Var = this.c;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                int i = zn6.G;
                zn6Var.a();
                bm.g3(new io6((byte) 1, pd3Var, zn6Var), 150L);
                break;
            default:
                jo6 jo6Var = (jo6) pd3Var.b;
                jo6Var.h(null);
                RadialProgressView radialProgressView = jo6Var.h0.O.d;
                RadialProgressView radialProgressView2 = zn6Var.h.d;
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
