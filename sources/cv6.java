// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei3 b;
    public final /* synthetic */ su6 c;

    public /* synthetic */ cv6(byte b, ei3 ei3Var, su6 su6Var) {
        this.a = b;
        this.b = ei3Var;
        this.c = su6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        su6 su6Var = this.c;
        ei3 ei3Var = this.b;
        switch (b) {
            case 0:
                int i = su6.J;
                su6Var.a();
                cn.h3(new cv6((byte) 1, ei3Var, su6Var), 150L);
                break;
            default:
                dv6 dv6Var = (dv6) ei3Var.a;
                dv6Var.h(null);
                RadialProgressView radialProgressView = dv6Var.m0.R.d;
                RadialProgressView radialProgressView2 = su6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.L = radialProgressView2.L;
                radialProgressView.M = radialProgressView2.M;
                radialProgressView.N = radialProgressView2.N;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.b(85L);
                break;
        }
    }
}
