// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hh1 extends s8f {
    public ab7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ ih1 f;

    public hh1(ih1 ih1Var) {
        this.f = ih1Var;
    }

    @Override // s8f
    public final void a() {
        ab7 ab7Var = this.a;
        ih1 ih1Var = this.f;
        if (ab7Var != null) {
            int indexOf = ih1Var.q0.indexOf(ab7Var) + ih1Var.F.f;
            if (indexOf >= 0) {
                ih1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            ih1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        ih1Var.W = true;
        ih1Var.j1();
        bm.f3(new ct0(this, (byte) 27));
    }

    @Override // s8f
    public final void c() {
        ih1 ih1Var = this.f;
        ih1Var.L0 = ih1Var.getNotificationCenter().p(ih1.S0, ih1Var.L0, true);
    }

    @Override // s8f
    public final void d(View view) {
        if (view instanceof yd2) {
            this.f.h.add((yd2) view);
        }
    }
}
