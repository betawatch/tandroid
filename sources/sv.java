// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sv extends e31 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public sv(ax1 ax1Var, hh7 hh7Var, vf2 vf2Var) {
        this.g = ax1Var;
        this.e = hh7Var;
        this.f = vf2Var;
    }

    @Override // e31
    public final void b() {
        switch (this.d) {
            case 0:
                xu5 xu5Var = (xu5) this.e;
                xu5Var.c.m(xu5Var.w, true);
                View view = xu5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                c(false);
                break;
            default:
                super.b();
                break;
        }
    }

    @Override // e31
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    an.i3(new ur1(((ax1) this.g).a, (byte) 9), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // e31
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                oj6 oj6Var = (oj6) obj3;
                xu5 xu5Var = (xu5) obj2;
                xu5Var.getClass();
                kj6 kj6Var = xu5Var.c;
                yx yxVar = (yx) obj;
                xu5Var.s = yxVar != null ? yxVar.b : null;
                kj6Var.m(xu5Var.w, true);
                if (yxVar != null) {
                    xu5Var.w = kj6.j(yxVar.d, oj6Var.i, 0.0f);
                    int v0 = fqd.v0(null, fqd.we, false);
                    xu5Var.w.h(fqd.q1(0.8f, v0), fqd.q1(1.3f, v0), fqd.q1(1.0f, v0), fqd.q1(4.0f, v0));
                    xu5Var.w.x.setStrokeWidth(an.O(1.25f));
                    kj6Var.b(xu5Var.w, yxVar);
                }
                View view = xu5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                qx1 qx1Var = ((ax1) obj3).a;
                qx1Var.Gc = ((hh7) obj2).i1();
                qx1Var.Hc = 0;
                qx1Var.Ic = null;
                ((vf2) obj).invalidate();
                break;
        }
    }

    public sv(xu5 xu5Var, yx yxVar, oj6 oj6Var) {
        this.e = xu5Var;
        this.f = yxVar;
        this.g = oj6Var;
    }
}
