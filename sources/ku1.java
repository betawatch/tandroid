// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ku1 extends r7h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ku1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r7h
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj;
                qx1Var.T9 = !z;
                if (z) {
                    if (qx1Var.E9 != null) {
                        qx1Var.Qc(0.0f);
                        qx1Var.E9 = null;
                    }
                    qx1Var.F9 = false;
                    qx1Var.L9 = false;
                    hv1 hv1Var = qx1Var.N9;
                    if (hv1Var != null) {
                        an.r(hv1Var.L);
                        hv1Var.a();
                    }
                }
                qx1Var.wd();
                break;
            case 1:
                di7 di7Var = (di7) obj;
                xh7 xh7Var = di7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = di7Var.s;
                ji7 ji7Var = di7Var.g0;
                if (ji7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (xh7Var.v - xh7Var.u <= wp7.w1(ji7Var.x).r4.d2.f()) {
                        ood oodVar = xh7Var.W;
                        hh7 a = di7Var.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                        lh7 lh7Var = ji7Var.d;
                        if (lh7Var.d == null) {
                            int i = xh7Var.u;
                            lh7Var.e = i;
                            int i2 = xh7Var.v;
                            lh7Var.f = i2;
                            lh7Var.d = fx1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(di7Var.M);
                            break;
                        }
                    } else {
                        di7Var.f();
                        break;
                    }
                }
                break;
            default:
                fm8 fm8Var = (fm8) obj;
                bm8 bm8Var = fm8Var.u1;
                boolean w = fm8Var.o0.c0.w();
                gvb gvbVar = ((xub) bm8Var).d;
                gvbVar.m1 = w;
                gvbVar.U();
                break;
        }
    }

    @Override // r7h
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                qx1 qx1Var = (qx1) this.b;
                aVar = ((e) qx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) qx1Var).actionBar;
                    if (aVar2.D()) {
                        qx1Var.S5(false);
                    }
                }
                qx1Var.o6();
                qx1Var.R3.j(58, 0L, null);
                break;
        }
    }
}
