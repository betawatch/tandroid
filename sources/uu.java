// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uu extends k21 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public uu(jw1 jw1Var, ug7 ug7Var, bf2 bf2Var) {
        this.g = jw1Var;
        this.e = ug7Var;
        this.f = bf2Var;
    }

    @Override // k21
    public final void b() {
        switch (this.d) {
            case 0:
                bu5 bu5Var = (bu5) this.e;
                bu5Var.c.m(bu5Var.w, true);
                View view = bu5Var.s;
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

    @Override // k21
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    cm.g3(new er1(((jw1) this.g).a, (byte) 8), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // k21
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ni6 ni6Var = (ni6) obj3;
                bu5 bu5Var = (bu5) obj2;
                bu5Var.getClass();
                ji6 ji6Var = bu5Var.c;
                ax axVar = (ax) obj;
                bu5Var.s = axVar != null ? axVar.b : null;
                ji6Var.m(bu5Var.w, true);
                if (axVar != null) {
                    bu5Var.w = ji6.j(axVar.d, ni6Var.i, 0.0f);
                    int v0 = j6c.v0(null, j6c.we, false);
                    bu5Var.w.h(j6c.p1(0.8f, v0), j6c.p1(1.3f, v0), j6c.p1(1.0f, v0), j6c.p1(4.0f, v0));
                    bu5Var.w.x.setStrokeWidth(cm.O(1.25f));
                    ji6Var.b(bu5Var.w, axVar);
                }
                View view = bu5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                zw1 zw1Var = ((jw1) obj3).a;
                zw1Var.Bc = ((ug7) obj2).f1();
                zw1Var.Cc = 0;
                zw1Var.Dc = null;
                ((bf2) obj).invalidate();
                break;
        }
    }

    public uu(bu5 bu5Var, ax axVar, ni6 ni6Var) {
        this.e = bu5Var;
        this.f = axVar;
        this.g = ni6Var;
    }
}
