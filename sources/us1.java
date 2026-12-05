// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class us1 extends o8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ us1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o8f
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
                        pl.r(tt1Var.I);
                        tt1Var.a();
                    }
                }
                bw1Var.ed();
                break;
            case 1:
                aa7 aa7Var = (aa7) obj;
                u97 u97Var = aa7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = aa7Var.s;
                ga7 ga7Var = aa7Var.d0;
                if (ga7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (u97Var.v - u97Var.u <= kh7.s1(ga7Var.x).n4.Y1.f()) {
                        ttb ttbVar = u97Var.W;
                        e97 a = aa7Var.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                        i97 i97Var = ga7Var.d;
                        if (i97Var.d == null) {
                            int i = u97Var.u;
                            i97Var.e = i;
                            int i2 = u97Var.v;
                            i97Var.f = i2;
                            i97Var.d = qv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(aa7Var.J);
                            break;
                        }
                    } else {
                        aa7Var.f();
                        break;
                    }
                }
                break;
            default:
                wc8 wc8Var = (wc8) obj;
                sc8 sc8Var = wc8Var.K1;
                boolean w = wc8Var.E0.W.w();
                ujb ujbVar = ((ljb) sc8Var).d;
                ujbVar.j1 = w;
                ujbVar.U();
                break;
        }
    }

    @Override // o8f
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                bw1 bw1Var = (bw1) this.b;
                aVar = ((e) bw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) bw1Var).actionBar;
                    if (aVar2.C()) {
                        bw1Var.L5(false);
                    }
                }
                bw1Var.i6();
                bw1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
