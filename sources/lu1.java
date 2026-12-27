// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lu1 extends f9h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // f9h
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj;
                rx1Var.T9 = !z;
                if (z) {
                    if (rx1Var.E9 != null) {
                        rx1Var.Qc(0.0f);
                        rx1Var.E9 = null;
                    }
                    rx1Var.F9 = false;
                    rx1Var.L9 = false;
                    iv1 iv1Var = rx1Var.N9;
                    if (iv1Var != null) {
                        an.r(iv1Var.L);
                        iv1Var.a();
                    }
                }
                rx1Var.wd();
                break;
            case 1:
                ri7 ri7Var = (ri7) obj;
                li7 li7Var = ri7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ri7Var.s;
                xi7 xi7Var = ri7Var.g0;
                if (xi7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (li7Var.v - li7Var.u <= kq7.w1(xi7Var.x).r4.e2.f()) {
                        xpd xpdVar = li7Var.W;
                        vh7 a = ri7Var.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                        zh7 zh7Var = xi7Var.d;
                        if (zh7Var.d == null) {
                            int i = li7Var.u;
                            zh7Var.e = i;
                            int i2 = li7Var.v;
                            zh7Var.f = i2;
                            zh7Var.d = gx1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(ri7Var.M);
                            break;
                        }
                    } else {
                        ri7Var.f();
                        break;
                    }
                }
                break;
            default:
                fn8 fn8Var = (fn8) obj;
                bn8 bn8Var = fn8Var.u1;
                boolean w = fn8Var.o0.c0.w();
                ewb ewbVar = ((vvb) bn8Var).d;
                ewbVar.m1 = w;
                ewbVar.U();
                break;
        }
    }

    @Override // f9h
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                rx1 rx1Var = (rx1) this.b;
                aVar = ((e) rx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) rx1Var).actionBar;
                    if (aVar2.D()) {
                        rx1Var.S5(false);
                    }
                }
                rx1Var.o6();
                rx1Var.R3.j(58, 0L, null);
                break;
        }
    }
}
