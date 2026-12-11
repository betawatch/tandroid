// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dt1 extends h9f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // h9f
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj;
                hw1Var.M9 = !z;
                if (z) {
                    if (hw1Var.x9 != null) {
                        hw1Var.Dc(0.0f);
                        hw1Var.x9 = null;
                    }
                    hw1Var.y9 = false;
                    hw1Var.E9 = false;
                    zt1 zt1Var = hw1Var.G9;
                    if (zt1Var != null) {
                        am.r(zt1Var.I);
                        zt1Var.a();
                    }
                }
                hw1Var.gd();
                break;
            case 1:
                ya7 ya7Var = (ya7) obj;
                sa7 sa7Var = ya7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ya7Var.s;
                eb7 eb7Var = ya7Var.d0;
                if (eb7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (sa7Var.v - sa7Var.u <= li7.s1(eb7Var.x).n4.X1.f()) {
                        sub subVar = sa7Var.W;
                        ca7 a = ya7Var.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                        ga7 ga7Var = eb7Var.d;
                        if (ga7Var.d == null) {
                            int i = sa7Var.u;
                            ga7Var.e = i;
                            int i2 = sa7Var.v;
                            ga7Var.f = i2;
                            ga7Var.d = wv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(ya7Var.J);
                            break;
                        }
                    } else {
                        ya7Var.f();
                        break;
                    }
                }
                break;
            default:
                zd8 zd8Var = (zd8) obj;
                vd8 vd8Var = zd8Var.q1;
                boolean w = zd8Var.k0.W.w();
                ukb ukbVar = ((lkb) vd8Var).d;
                ukbVar.j1 = w;
                ukbVar.U();
                break;
        }
    }

    @Override // h9f
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                hw1 hw1Var = (hw1) this.b;
                aVar = ((e) hw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) hw1Var).actionBar;
                    if (aVar2.C()) {
                        hw1Var.M5(false);
                    }
                }
                hw1Var.j6();
                hw1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
