// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ev extends d21 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public ev(kv1 kv1Var, xa7 xa7Var, od2 od2Var) {
        this.g = kv1Var;
        this.e = xa7Var;
        this.f = od2Var;
    }

    @Override // d21
    public final void b() {
        switch (this.d) {
            case 0:
                kp5 kp5Var = (kp5) this.e;
                kp5Var.c.m(kp5Var.w, true);
                View view = kp5Var.s;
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

    @Override // d21
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    nm.i3(new kq1(((kv1) this.g).a, (byte) 9), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // d21
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ld6 ld6Var = (ld6) obj3;
                kp5 kp5Var = (kp5) obj2;
                kp5Var.getClass();
                hd6 hd6Var = kp5Var.c;
                kx kxVar = (kx) obj;
                kp5Var.s = kxVar != null ? kxVar.b : null;
                hd6Var.m(kp5Var.w, true);
                if (kxVar != null) {
                    kp5Var.w = hd6.j(kxVar.d, ld6Var.i, 0.0f);
                    int v0 = aje.v0(null, aje.we, false);
                    kp5Var.w.h(aje.q1(0.8f, v0), aje.q1(1.3f, v0), aje.q1(1.0f, v0), aje.q1(4.0f, v0));
                    kp5Var.w.x.setStrokeWidth(nm.O(1.25f));
                    hd6Var.b(kp5Var.w, kxVar);
                }
                View view = kp5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                yv1 yv1Var = ((kv1) obj3).a;
                yv1Var.Gc = ((xa7) obj2).j1();
                yv1Var.Hc = 0;
                yv1Var.Ic = null;
                ((od2) obj).invalidate();
                break;
        }
    }

    public ev(kp5 kp5Var, kx kxVar, ld6 ld6Var) {
        this.e = kp5Var;
        this.f = kxVar;
        this.g = ld6Var;
    }
}
