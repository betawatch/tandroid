// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en4 b;
    public final /* synthetic */ po6 c;

    public /* synthetic */ ap6(byte b, en4 en4Var, po6 po6Var) {
        this.a = b;
        this.b = en4Var;
        this.c = po6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po6 po6Var = this.c;
        en4 en4Var = this.b;
        switch (b) {
            case 0:
                int i = po6.G;
                po6Var.a();
                bm.h3(new ap6((byte) 1, en4Var, po6Var), 150L);
                break;
            default:
                bp6 bp6Var = (bp6) en4Var.b;
                bp6Var.h(null);
                RadialProgressView radialProgressView = bp6Var.j0.O.d;
                RadialProgressView radialProgressView2 = po6Var.h.d;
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
