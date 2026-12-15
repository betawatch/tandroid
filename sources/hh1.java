// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hh1 extends u8f {
    public bb7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ ih1 f;

    public hh1(ih1 ih1Var) {
        this.f = ih1Var;
    }

    @Override // u8f
    public final void a() {
        bb7 bb7Var = this.a;
        ih1 ih1Var = this.f;
        if (bb7Var != null) {
            int indexOf = ih1Var.q0.indexOf(bb7Var) + ih1Var.F.f;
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

    @Override // u8f
    public final void c() {
        ih1 ih1Var = this.f;
        ih1Var.L0 = ih1Var.getNotificationCenter().p(ih1.S0, ih1Var.L0, true);
    }

    @Override // u8f
    public final void d(View view) {
        if (view instanceof yd2) {
            this.f.h.add((yd2) view);
        }
    }
}
