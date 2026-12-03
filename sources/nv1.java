// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nv1 extends x3f {
    public u87 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final /* synthetic */ cw1 h;

    public nv1(cw1 cw1Var) {
        this.h = cw1Var;
    }

    @Override // x3f
    public final void a() {
        u87 u87Var = this.a;
        cw1 cw1Var = this.h;
        lu1 lu1Var = cw1Var.D0;
        if (u87Var != null) {
            lu1Var.O();
            int indexOf = cw1Var.M6.indexOf(this.a) + cw1Var.D0.K;
            if (indexOf >= 0) {
                cw1Var.C0.h1(indexOf, (int) ((this.e + this.g) - cw1Var.R9), this.f);
            }
        } else {
            lu1Var.O();
            cw1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        cw1Var.B3 = true;
        cw1Var.Gd(false);
        pl.e3(new cp1(this, (byte) 11));
    }

    @Override // x3f
    public final void c() {
        cw1 cw1Var = this.h;
        cw1Var.ha = cw1Var.getNotificationCenter().p(cw1.Nd, cw1Var.ha, true);
        xs1 xs1Var = cw1Var.Va;
        if (xs1Var.n) {
            xs1Var.e();
        }
    }

    @Override // x3f
    public final void d(View view) {
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            md2Var.setDelegate(null);
            md2Var.setResourcesProvider(null);
        }
    }
}
