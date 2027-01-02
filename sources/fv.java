// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fv extends o11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public fv(ik5 ik5Var, gx gxVar, y76 y76Var) {
        this.d = (byte) 0;
        this.e = ik5Var;
        this.f = gxVar;
        this.g = y76Var;
    }

    @Override // o11
    public final void b() {
        switch (this.d) {
            case 0:
                ik5 ik5Var = (ik5) this.e;
                ik5Var.c.n(ik5Var.w, true);
                View view = ik5Var.s;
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

    @Override // o11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    pm.i3(new mp1(((wt1) this.g).a, (byte) 9), 250L);
                    break;
                }
                break;
            case 2:
                if (!z) {
                    pm.i3(new ht6((x76) this.e, (byte) 27), 240L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // o11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.g;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                y76 y76Var = (y76) obj2;
                ik5 ik5Var = (ik5) obj3;
                ik5Var.getClass();
                u76 u76Var = ik5Var.c;
                gx gxVar = (gx) obj;
                ik5Var.s = gxVar != null ? gxVar.b : null;
                u76Var.n(ik5Var.w, true);
                if (gxVar != null) {
                    ik5Var.w = u76.k(gxVar.d, y76Var.i, 0.0f);
                    int v0 = eve.v0(null, eve.we, false);
                    ik5Var.w.g(eve.q1(0.8f, v0), eve.q1(1.3f, v0), eve.q1(1.0f, v0), eve.q1(4.0f, v0));
                    ik5Var.w.x.setStrokeWidth(pm.O(1.25f));
                    u76Var.b(ik5Var.w, gxVar);
                }
                View view = ik5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            case 1:
                ku1 ku1Var = ((wt1) obj2).a;
                ku1Var.Gc = ((n57) obj3).j1();
                ku1Var.Hc = 0;
                ku1Var.Ic = null;
                ((nb2) obj).invalidate();
                break;
            default:
                x76 x76Var = (x76) obj3;
                x76Var.setLoading(((m7g) obj2).s0(x76Var, (CharacterStyle) obj));
                break;
        }
    }

    public /* synthetic */ fv(Object obj, Object obj2, Object obj3, byte b) {
        this.d = b;
        this.g = obj;
        this.e = obj2;
        this.f = obj3;
    }
}
