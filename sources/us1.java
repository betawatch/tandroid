// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class us1 extends u6f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ us1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u6f
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                bw1Var.M9 = !z;
                if (z) {
                    if (bw1Var.x9 != null) {
                        bw1Var.Bc(0.0f);
                        bw1Var.x9 = null;
                    }
                    bw1Var.y9 = false;
                    bw1Var.E9 = false;
                    tt1 tt1Var = bw1Var.G9;
                    if (tt1Var != null) {
                        ol.r(tt1Var.I);
                        tt1Var.a();
                    }
                }
                bw1Var.dd();
                break;
            case 1:
                o97 o97Var = (o97) obj;
                i97 i97Var = o97Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = o97Var.s;
                u97 u97Var = o97Var.d0;
                if (u97Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (i97Var.v - i97Var.u <= yg7.s1(u97Var.x).l4.X1.f()) {
                        fsb fsbVar = i97Var.W;
                        s87 a = o97Var.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                        w87 w87Var = u97Var.d;
                        if (w87Var.d == null) {
                            int i = i97Var.u;
                            w87Var.e = i;
                            int i2 = i97Var.v;
                            w87Var.f = i2;
                            w87Var.d = qv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(o97Var.J);
                            break;
                        }
                    } else {
                        o97Var.f();
                        break;
                    }
                }
                break;
            default:
                nb8 nb8Var = (nb8) obj;
                ib8 ib8Var = nb8Var.K1;
                boolean w = nb8Var.E0.W.w();
                gib gibVar = ((xhb) ib8Var).d;
                gibVar.j1 = w;
                gibVar.U();
                break;
        }
    }

    @Override // u6f
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                bw1 bw1Var = (bw1) this.b;
                aVar = ((e) bw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) bw1Var).actionBar;
                    if (aVar2.B()) {
                        bw1Var.L5(false);
                    }
                }
                bw1Var.i6();
                bw1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
