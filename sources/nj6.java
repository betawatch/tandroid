// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se3 b;
    public final /* synthetic */ ej6 c;

    public /* synthetic */ nj6(byte b, se3 se3Var, ej6 ej6Var) {
        this.a = b;
        this.b = se3Var;
        this.c = ej6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej6 ej6Var = this.c;
        se3 se3Var = this.b;
        switch (b) {
            case 0:
                int i = ej6.J;
                ej6Var.a();
                pm.i3(new nj6((byte) 1, se3Var, ej6Var), 150L);
                break;
            default:
                oj6 oj6Var = (oj6) se3Var.b;
                oj6Var.h(null);
                RadialProgressView radialProgressView = oj6Var.n0.R.d;
                RadialProgressView radialProgressView2 = ej6Var.h.d;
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
