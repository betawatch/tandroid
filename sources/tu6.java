// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al3 b;
    public final /* synthetic */ ku6 c;

    public /* synthetic */ tu6(byte b, al3 al3Var, ku6 ku6Var) {
        this.a = b;
        this.b = al3Var;
        this.c = ku6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku6 ku6Var = this.c;
        al3 al3Var = this.b;
        switch (b) {
            case 0:
                int i = ku6.J;
                ku6Var.a();
                an.i3(new tu6((byte) 1, al3Var, ku6Var), 150L);
                break;
            default:
                uu6 uu6Var = (uu6) al3Var.b;
                uu6Var.h(null);
                RadialProgressView radialProgressView = uu6Var.m0.R.d;
                RadialProgressView radialProgressView2 = ku6Var.h.d;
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
