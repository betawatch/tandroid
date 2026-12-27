// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bx1 extends w3h {
    public hh7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final /* synthetic */ qx1 h;

    public bx1(qx1 qx1Var) {
        this.h = qx1Var;
    }

    @Override // w3h
    public final void a() {
        hh7 hh7Var = this.a;
        qx1 qx1Var = this.h;
        yv1 yv1Var = qx1Var.H0;
        if (hh7Var != null) {
            yv1Var.O();
            int indexOf = qx1Var.R6.indexOf(this.a) + qx1Var.H0.N;
            if (indexOf >= 0) {
                qx1Var.G0.h1(indexOf, (int) ((this.e + this.g) - qx1Var.Y9), this.f);
            }
        } else {
            yv1Var.O();
            qx1Var.G0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        qx1Var.F3 = true;
        qx1Var.Zd(false);
        an.h3(new sq1(this, (byte) 12));
    }

    @Override // w3h
    public final void c() {
        qx1 qx1Var = this.h;
        qx1Var.ra = qx1Var.getNotificationCenter().p(qx1.ee, qx1Var.ra, true);
        lu1 lu1Var = qx1Var.fb;
        if (lu1Var.n) {
            lu1Var.e();
        }
    }

    @Override // w3h
    public final void d(View view) {
        if (view instanceof vf2) {
            vf2 vf2Var = (vf2) view;
            vf2Var.setDelegate(null);
            vf2Var.setResourcesProvider(null);
        }
    }
}
