// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hh1 extends w8f {
    public db7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ ih1 f;

    public hh1(ih1 ih1Var) {
        this.f = ih1Var;
    }

    @Override // w8f
    public final void a() {
        db7 db7Var = this.a;
        ih1 ih1Var = this.f;
        if (db7Var != null) {
            int indexOf = ih1Var.q0.indexOf(db7Var) + ih1Var.F.f;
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

    @Override // w8f
    public final void c() {
        ih1 ih1Var = this.f;
        ih1Var.L0 = ih1Var.getNotificationCenter().p(ih1.S0, ih1Var.L0, true);
    }

    @Override // w8f
    public final void d(View view) {
        if (view instanceof yd2) {
            this.f.h.add((yd2) view);
        }
    }
}
