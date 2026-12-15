// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b20 implements yyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yyb
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // yyb
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p30) obj).z0();
                break;
            case 1:
                yh3 yh3Var = ((l81) obj).a0;
                if (yh3Var != null) {
                    yh3Var.o0(vxb.v0(null, vxb.b5, false));
                    break;
                }
                break;
            case 2:
                ((gw1) obj).ub();
                break;
            case 3:
                ((i62) obj).f0();
                break;
            case 4:
                ((lf2) obj).h.f();
                break;
            case 5:
                p pVar = (p) obj;
                t7 t7Var = pVar.J;
                t7Var.setIconColor(vxb.u0(vxb.A6, pVar.e0));
                vxb.A1(vxb.u0(vxb.C5, pVar.e0), t7Var.getBackground());
                t7Var.O(vxb.u0(vxb.y8, pVar.e0), false);
                t7Var.O(vxb.u0(vxb.z8, pVar.e0), true);
                t7Var.I(vxb.u0(vxb.A8, pVar.e0));
                break;
            case 6:
                nm3 nm3Var = (nm3) obj;
                ul3 ul3Var = nm3Var.D0;
                if (ul3Var != null) {
                    s6 actionMode = ul3Var.getActionMode();
                    if (actionMode != null) {
                        xyb.h(vxb.q8, nm3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = nm3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(nm3Var.getThemedColor(vxb.s8), PorterDuff.Mode.SRC_IN));
                        break;
                    }
                }
                break;
            case 7:
                ((f75) obj).y0();
                break;
            case 8:
                ((gy5) obj).b0(true);
                break;
            case 9:
                ((io6) obj).R1();
                break;
            case 10:
                ((tq6) obj).e0();
                break;
            case 11:
                ((id7) obj).d0();
                break;
            case 12:
                ((uc8) obj).K0();
                break;
            case 13:
                ((mr8) obj).C0();
                break;
            case 14:
                ((PremiumPreviewFragment) obj).A0();
                break;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).R3();
                break;
            case 16:
                ((ld9) obj).b.f();
                break;
            case 17:
                d6a d6aVar = ((ul3) obj).A0;
                if (d6aVar != null) {
                    d6aVar.setTextColor(vxb.v0(null, vxb.s8, false));
                    break;
                }
                break;
            case 18:
                ((Runnable) obj).run();
                break;
            case 19:
                ((pbb) obj).t0();
                break;
            case 20:
                ((meb) obj).M0(false);
                break;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof os) {
                        ((os) childAt).getAdapter().f();
                    } else if (childAt instanceof xb8) {
                        ((xb8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View R = themeActivity.b.R(i2);
                    if (R instanceof os) {
                        ((os) R).getAdapter().f();
                    } else if (R instanceof xb8) {
                        ((xb8) R).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Y = themeActivity.b.Y(i3);
                    if (Y instanceof os) {
                        ((os) Y).getAdapter().f();
                    } else if (Y instanceof xb8) {
                        ((xb8) Y).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View Q = themeActivity.b.Q(i4);
                    if (Q instanceof os) {
                        ((os) Q).getAdapter().f();
                    } else if (Q instanceof xb8) {
                        ((xb8) Q).updateColors();
                    }
                }
                break;
            case 22:
                ((p0c) obj).T0();
                break;
            case 23:
                ((c7c) obj).a0();
                break;
            default:
                ((dgc) obj).d();
                break;
        }
    }

    private final void A(float f) {
    }

    private final void c(float f) {
    }

    private final void d(float f) {
    }

    private final void e(float f) {
    }

    private final void f(float f) {
    }

    private final void g(float f) {
    }

    private final void h(float f) {
    }

    private final void i(float f) {
    }

    private final void j(float f) {
    }

    private final void k(float f) {
    }

    private final void l(float f) {
    }

    private final void m(float f) {
    }

    private final void n(float f) {
    }

    private final void o(float f) {
    }

    private final void p(float f) {
    }

    private final void q(float f) {
    }

    private final void r(float f) {
    }

    private final void s(float f) {
    }

    private final void t(float f) {
    }

    private final void u(float f) {
    }

    private final void v(float f) {
    }

    private final void w(float f) {
    }

    private final void x(float f) {
    }

    private final void y(float f) {
    }

    private final void z(float f) {
    }
}
