// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad3 b;
    public final /* synthetic */ wl6 c;

    public /* synthetic */ gm6(byte b, ad3 ad3Var, wl6 wl6Var) {
        this.a = b;
        this.b = ad3Var;
        this.c = wl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl6 wl6Var = this.c;
        ad3 ad3Var = this.b;
        switch (b) {
            case 0:
                int i = wl6.G;
                wl6Var.a();
                ul.f3(new gm6((byte) 1, ad3Var, wl6Var), 150L);
                break;
            default:
                hm6 hm6Var = (hm6) ad3Var.b;
                hm6Var.h(null);
                RadialProgressView radialProgressView = hm6Var.h0.O.d;
                RadialProgressView radialProgressView2 = wl6Var.h.d;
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
