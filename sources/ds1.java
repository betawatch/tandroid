// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ds1 extends oci {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ds1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oci
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) obj;
                wu1Var.T9 = !z;
                if (z) {
                    if (wu1Var.E9 != null) {
                        wu1Var.Sc(0.0f);
                        wu1Var.E9 = null;
                    }
                    wu1Var.F9 = false;
                    wu1Var.L9 = false;
                    xs1 xs1Var = wu1Var.N9;
                    if (xs1Var != null) {
                        pm.r(xs1Var.L);
                        xs1Var.a();
                    }
                }
                wu1Var.yd();
                break;
            case 1:
                s87 s87Var = (s87) obj;
                n87 n87Var = s87Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s87Var.s;
                y87 y87Var = s87Var.g0;
                if (y87Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (n87Var.v - n87Var.u <= gg7.w1(y87Var.x).r4.f2.f()) {
                        hte hteVar = n87Var.W;
                        z77 a = s87Var.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                        d87 d87Var = y87Var.d;
                        if (d87Var.d == null) {
                            int i = n87Var.u;
                            d87Var.e = i;
                            int i2 = n87Var.v;
                            d87Var.f = i2;
                            d87Var.d = nu1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(s87Var.M);
                            break;
                        }
                    } else {
                        s87Var.f();
                        break;
                    }
                }
                break;
            default:
                xb8 xb8Var = (xb8) obj;
                tb8 tb8Var = xb8Var.u1;
                boolean w = xb8Var.o0.c0.w();
                efb efbVar = ((web) tb8Var).d;
                efbVar.m1 = w;
                efbVar.U();
                break;
        }
    }

    @Override // oci
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                wu1 wu1Var = (wu1) this.b;
                aVar = ((e) wu1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) wu1Var).actionBar;
                    if (aVar2.D()) {
                        wu1Var.S5(false);
                    }
                }
                wu1Var.o6();
                wu1Var.R3.j(58, 0L, null);
                break;
        }
    }
}
