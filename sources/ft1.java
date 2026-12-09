// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ft1 extends q9f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ft1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // q9f
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj;
                kw1Var.M9 = !z;
                if (z) {
                    if (kw1Var.x9 != null) {
                        kw1Var.Cc(0.0f);
                        kw1Var.x9 = null;
                    }
                    kw1Var.y9 = false;
                    kw1Var.E9 = false;
                    cu1 cu1Var = kw1Var.G9;
                    if (cu1Var != null) {
                        bm.r(cu1Var.I);
                        cu1Var.a();
                    }
                }
                kw1Var.fd();
                break;
            case 1:
                lb7 lb7Var = (lb7) obj;
                fb7 fb7Var = lb7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = lb7Var.s;
                rb7 rb7Var = lb7Var.d0;
                if (rb7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (fb7Var.v - fb7Var.u <= xi7.s1(rb7Var.x).n4.Y1.f()) {
                        wub wubVar = fb7Var.W;
                        pa7 a = lb7Var.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                        ta7 ta7Var = rb7Var.d;
                        if (ta7Var.d == null) {
                            int i = fb7Var.u;
                            ta7Var.e = i;
                            int i2 = fb7Var.v;
                            ta7Var.f = i2;
                            ta7Var.d = zv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(lb7Var.J);
                            break;
                        }
                    } else {
                        lb7Var.f();
                        break;
                    }
                }
                break;
            default:
                ie8 ie8Var = (ie8) obj;
                ee8 ee8Var = ie8Var.q1;
                boolean w = ie8Var.k0.W.w();
                zkb zkbVar = ((qkb) ee8Var).d;
                zkbVar.j1 = w;
                zkbVar.U();
                break;
        }
    }

    @Override // q9f
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                kw1 kw1Var = (kw1) this.b;
                aVar = ((e) kw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) kw1Var).actionBar;
                    if (aVar2.C()) {
                        kw1Var.L5(false);
                    }
                }
                kw1Var.i6();
                kw1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
