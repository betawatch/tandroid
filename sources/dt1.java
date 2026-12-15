// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dt1 extends nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nbf
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                gw1Var.M9 = !z;
                if (z) {
                    if (gw1Var.x9 != null) {
                        gw1Var.Ac(0.0f);
                        gw1Var.x9 = null;
                    }
                    gw1Var.y9 = false;
                    gw1Var.E9 = false;
                    zt1 zt1Var = gw1Var.G9;
                    if (zt1Var != null) {
                        bm.r(zt1Var.I);
                        zt1Var.a();
                    }
                }
                gw1Var.ed();
                break;
            case 1:
                xb7 xb7Var = (xb7) obj;
                rb7 rb7Var = xb7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xb7Var.s;
                dc7 dc7Var = xb7Var.d0;
                if (dc7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (rb7Var.v - rb7Var.u <= mj7.s1(dc7Var.x).n4.W1.f()) {
                        owb owbVar = rb7Var.W;
                        bb7 a = xb7Var.a(owbVar != null ? ((yd2) owbVar).getMessageObject() : null);
                        fb7 fb7Var = dc7Var.d;
                        if (fb7Var.d == null) {
                            int i = rb7Var.u;
                            fb7Var.e = i;
                            int i2 = rb7Var.v;
                            fb7Var.f = i2;
                            fb7Var.d = vv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(xb7Var.J);
                            break;
                        }
                    } else {
                        xb7Var.f();
                        break;
                    }
                }
                break;
            default:
                ff8 ff8Var = (ff8) obj;
                bf8 bf8Var = ff8Var.r1;
                boolean w = ff8Var.l0.W.w();
                qmb qmbVar = ((hmb) bf8Var).d;
                qmbVar.j1 = w;
                qmbVar.U();
                break;
        }
    }

    @Override // nbf
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                gw1 gw1Var = (gw1) this.b;
                aVar = ((e) gw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) gw1Var).actionBar;
                    if (aVar2.C()) {
                        gw1Var.K5(false);
                    }
                }
                gw1Var.h6();
                gw1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
