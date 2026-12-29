// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class at1 extends v3i {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ at1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v3i
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj;
                yv1Var.T9 = !z;
                if (z) {
                    if (yv1Var.E9 != null) {
                        yv1Var.Sc(0.0f);
                        yv1Var.E9 = null;
                    }
                    yv1Var.F9 = false;
                    yv1Var.L9 = false;
                    vt1 vt1Var = yv1Var.N9;
                    if (vt1Var != null) {
                        nm.r(vt1Var.L);
                        vt1Var.a();
                    }
                }
                yv1Var.yd();
                break;
            case 1:
                wc7 wc7Var = (wc7) obj;
                rc7 rc7Var = wc7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wc7Var.s;
                cd7 cd7Var = wc7Var.g0;
                if (cd7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (rc7Var.v - rc7Var.u <= mk7.w1(cd7Var.x).r4.f2.f()) {
                        fke fkeVar = rc7Var.W;
                        dc7 a = wc7Var.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                        hc7 hc7Var = cd7Var.d;
                        if (hc7Var.d == null) {
                            int i = rc7Var.u;
                            hc7Var.e = i;
                            int i2 = rc7Var.v;
                            hc7Var.f = i2;
                            hc7Var.d = pv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(wc7Var.M);
                            break;
                        }
                    } else {
                        wc7Var.f();
                        break;
                    }
                }
                break;
            default:
                tg8 tg8Var = (tg8) obj;
                pg8 pg8Var = tg8Var.u1;
                boolean w = tg8Var.o0.c0.w();
                lmb lmbVar = ((cmb) pg8Var).d;
                lmbVar.m1 = w;
                lmbVar.U();
                break;
        }
    }

    @Override // v3i
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                aVar = ((e) yv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yv1Var).actionBar;
                    if (aVar2.D()) {
                        yv1Var.S5(false);
                    }
                }
                yv1Var.o6();
                yv1Var.R3.j(58, 0L, null);
                break;
        }
    }
}
