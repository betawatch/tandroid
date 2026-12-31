// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fv extends t11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public fv(gm5 gm5Var, gx gxVar, ba6 ba6Var) {
        this.d = (byte) 0;
        this.e = gm5Var;
        this.f = gxVar;
        this.g = ba6Var;
    }

    @Override // t11
    public final void b() {
        switch (this.d) {
            case 0:
                gm5 gm5Var = (gm5) this.e;
                gm5Var.c.m(gm5Var.w, true);
                View view = gm5Var.s;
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

    @Override // t11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    pm.i3(new tp1(((iu1) this.g).a, (byte) 9), 250L);
                    break;
                }
                break;
            case 2:
                if (!z) {
                    pm.i3(new pt6((aa6) this.e, (byte) 28), 240L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // t11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.g;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ba6 ba6Var = (ba6) obj2;
                gm5 gm5Var = (gm5) obj3;
                gm5Var.getClass();
                x96 x96Var = gm5Var.c;
                gx gxVar = (gx) obj;
                gm5Var.s = gxVar != null ? gxVar.b : null;
                x96Var.m(gm5Var.w, true);
                if (gxVar != null) {
                    gm5Var.w = x96.j(gxVar.d, ba6Var.i, 0.0f);
                    int v0 = ave.v0(null, ave.we, false);
                    gm5Var.w.g(ave.q1(0.8f, v0), ave.q1(1.3f, v0), ave.q1(1.0f, v0), ave.q1(4.0f, v0));
                    gm5Var.w.x.setStrokeWidth(pm.O(1.25f));
                    x96Var.b(gm5Var.w, gxVar);
                }
                View view = gm5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            case 1:
                wu1 wu1Var = ((iu1) obj2).a;
                wu1Var.Gc = ((z77) obj3).j1();
                wu1Var.Hc = 0;
                wu1Var.Ic = null;
                ((hc2) obj).invalidate();
                break;
            default:
                aa6 aa6Var = (aa6) obj3;
                aa6Var.setLoading(((sca) obj2).R(aa6Var, (CharacterStyle) obj));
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
