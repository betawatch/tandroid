// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e44 b;
    public final /* synthetic */ ji6 c;

    public /* synthetic */ ti6(byte b, e44 e44Var, ji6 ji6Var) {
        this.a = b;
        this.b = e44Var;
        this.c = ji6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ji6 ji6Var = this.c;
        e44 e44Var = this.b;
        switch (b) {
            case 0:
                int i = ji6.G;
                ji6Var.a();
                gl.e3(new ti6((byte) 1, e44Var, ji6Var), 150L);
                break;
            default:
                ui6 ui6Var = (ui6) e44Var.b;
                ui6Var.h(null);
                RadialProgressView radialProgressView = ui6Var.h0.O.d;
                RadialProgressView radialProgressView2 = ji6Var.h.d;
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
