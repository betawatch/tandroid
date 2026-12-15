// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rv1 extends s8f {
    public ab7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final /* synthetic */ gw1 h;

    public rv1(gw1 gw1Var) {
        this.h = gw1Var;
    }

    @Override // s8f
    public final void a() {
        ab7 ab7Var = this.a;
        gw1 gw1Var = this.h;
        pu1 pu1Var = gw1Var.D0;
        if (ab7Var != null) {
            pu1Var.O();
            int indexOf = gw1Var.M6.indexOf(this.a) + gw1Var.D0.K;
            if (indexOf >= 0) {
                gw1Var.C0.h1(indexOf, (int) ((this.e + this.g) - gw1Var.R9), this.f);
            }
        } else {
            pu1Var.O();
            gw1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        gw1Var.B3 = true;
        gw1Var.Hd(false);
        bm.f3(new hp1(this, (byte) 11));
    }

    @Override // s8f
    public final void c() {
        gw1 gw1Var = this.h;
        gw1Var.ka = gw1Var.getNotificationCenter().p(gw1.Vd, gw1Var.ka, true);
        et1 et1Var = gw1Var.Ya;
        if (et1Var.n) {
            et1Var.e();
        }
    }

    @Override // s8f
    public final void d(View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.setDelegate(null);
            yd2Var.setResourcesProvider(null);
        }
    }
}
