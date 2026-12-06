// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class at1 extends t8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ at1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // t8f
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                gw1Var.M9 = !z;
                if (z) {
                    if (gw1Var.x9 != null) {
                        gw1Var.Cc(0.0f);
                        gw1Var.x9 = null;
                    }
                    gw1Var.y9 = false;
                    gw1Var.E9 = false;
                    yt1 yt1Var = gw1Var.G9;
                    if (yt1Var != null) {
                        ul.r(yt1Var.I);
                        yt1Var.a();
                    }
                }
                gw1Var.fd();
                break;
            case 1:
                ga7 ga7Var = (ga7) obj;
                aa7 aa7Var = ga7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ga7Var.s;
                ma7 ma7Var = ga7Var.d0;
                if (ma7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (aa7Var.v - aa7Var.u <= qh7.s1(ma7Var.x).n4.Y1.f()) {
                        aub aubVar = aa7Var.W;
                        k97 a = ga7Var.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                        o97 o97Var = ma7Var.d;
                        if (o97Var.d == null) {
                            int i = aa7Var.u;
                            o97Var.e = i;
                            int i2 = aa7Var.v;
                            o97Var.f = i2;
                            o97Var.d = vv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(ga7Var.J);
                            break;
                        }
                    } else {
                        ga7Var.f();
                        break;
                    }
                }
                break;
            default:
                dd8 dd8Var = (dd8) obj;
                zc8 zc8Var = dd8Var.q1;
                boolean w = dd8Var.k0.W.w();
                dkb dkbVar = ((ujb) zc8Var).d;
                dkbVar.j1 = w;
                dkbVar.U();
                break;
        }
    }

    @Override // t8f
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
                        gw1Var.L5(false);
                    }
                }
                gw1Var.i6();
                gw1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
