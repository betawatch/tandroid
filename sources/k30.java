// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k30 implements ird {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ird
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // ird
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((y40) obj).A0();
                break;
            case 1:
                jl3 jl3Var = ((w91) obj).d0;
                if (jl3Var != null) {
                    jl3Var.p0(fqd.v0(null, fqd.b5, false));
                    break;
                }
                break;
            case 2:
                ((qx1) obj).Ib();
                break;
            case 3:
                ((z72) obj).f0();
                break;
            case 4:
                ((hh2) obj).h.f();
                break;
            case 5:
                q qVar = (q) obj;
                t7 t7Var = qVar.M;
                t7Var.setIconColor(fqd.u0(fqd.A6, qVar.h0));
                fqd.B1(fqd.u0(fqd.C5, qVar.h0), t7Var.getBackground());
                t7Var.O(fqd.u0(fqd.y8, qVar.h0), false);
                t7Var.O(fqd.u0(fqd.z8, qVar.h0), true);
                t7Var.I(fqd.u0(fqd.A8, qVar.h0));
                break;
            case 6:
                yp3 yp3Var = (yp3) obj;
                fp3 fp3Var = yp3Var.G0;
                if (fp3Var != null) {
                    s6 actionMode = fp3Var.getActionMode();
                    if (actionMode != null) {
                        hrd.h(fqd.q8, yp3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = yp3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(yp3Var.getThemedColor(fqd.s8), PorterDuff.Mode.SRC_IN));
                        break;
                    }
                }
                break;
            case 7:
                ((ad5) obj).F0();
                break;
            case 8:
                ((m46) obj).i0(true);
                break;
            case 9:
                ((vu6) obj).g2();
                break;
            case 10:
                ((hx6) obj).l0();
                break;
            case 11:
                ((sj7) obj).k0();
                break;
            case 12:
                ((xj8) obj).R0();
                break;
            case 13:
                ((sy8) obj).D0();
                break;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).d4();
                break;
            case 16:
                ((bl9) obj).b.f();
                break;
            case 17:
                iea ieaVar = ((fp3) obj).D0;
                if (ieaVar != null) {
                    ieaVar.setTextColor(fqd.v0(null, fqd.s8, false));
                    break;
                }
                break;
            case 18:
                ((Runnable) obj).run();
                break;
            case 19:
                ((fkb) obj).A0();
                break;
            case 20:
                ((cnb) obj).N0(false);
                break;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof ot) {
                        ((ot) childAt).getAdapter().f();
                    } else if (childAt instanceof aj8) {
                        ((aj8) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof ot) {
                        ((ot) S).getAdapter().f();
                    } else if (S instanceof aj8) {
                        ((aj8) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof ot) {
                        ((ot) Z).getAdapter().f();
                    } else if (Z instanceof aj8) {
                        ((aj8) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof ot) {
                        ((ot) R).getAdapter().f();
                    } else if (R instanceof aj8) {
                        ((aj8) R).updateColors();
                    }
                }
                break;
            case 22:
                ((atd) obj).a1();
                break;
            case 23:
                ((rzd) obj).h0();
                break;
            default:
                ((b9e) obj).d();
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
