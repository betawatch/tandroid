// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t00 implements orb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // orb
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // orb
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i20) obj).F0();
                break;
            case 1:
                mf3 mf3Var = ((a71) obj).a0;
                if (mf3Var != null) {
                    mf3Var.s0(pqb.w0(null, pqb.h5, false));
                    break;
                }
                break;
            case 2:
                ((cv1) obj).wb();
                break;
            case 3:
                ((x42) obj).P();
                break;
            case 4:
                ((md2) obj).h.f();
                break;
            case 5:
                p pVar = (p) obj;
                r7 r7Var = pVar.J;
                r7Var.setIconColor(pqb.v0(pqb.G6, pVar.e0));
                pqb.A1(pqb.v0(pqb.I5, pVar.e0), r7Var.getBackground());
                r7Var.O(pqb.v0(pqb.E8, pVar.e0), false);
                r7Var.O(pqb.v0(pqb.F8, pVar.e0), true);
                r7Var.I(pqb.v0(pqb.G8, pVar.e0));
                break;
            case 6:
                dk3 dk3Var = (dk3) obj;
                kj3 kj3Var = dk3Var.D0;
                if (kj3Var != null) {
                    r6 actionMode = kj3Var.getActionMode();
                    if (actionMode != null) {
                        nrb.h(pqb.w8, dk3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = dk3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(dk3Var.getThemedColor(pqb.y8), PorterDuff.Mode.SRC_IN));
                        break;
                    }
                }
                break;
            case 7:
                ((j25) obj).w0();
                break;
            case 8:
                ((ys5) obj).Y(true);
                break;
            case 9:
                ((vi6) obj).O1();
                break;
            case 10:
                ((hl6) obj).b0();
                break;
            case 11:
                ((g87) obj).a0();
                break;
            case 12:
                ((g68) obj).I0();
                break;
            case 13:
                ((wk8) obj).I0();
                break;
            case 14:
                ((PremiumPreviewFragment) obj).y0();
                break;
            case 15:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).F3();
                break;
            case 16:
                ((v69) obj).b.f();
                break;
            case 17:
                wz9 wz9Var = ((kj3) obj).A0;
                if (wz9Var != null) {
                    wz9Var.setTextColor(pqb.w0(null, pqb.y8, false));
                    break;
                }
                break;
            case 18:
                ((Runnable) obj).run();
                break;
            case 19:
                ((k4b) obj).q0();
                break;
            case 20:
                ((i7b) obj).S0(false);
                break;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof or) {
                        ((or) childAt).getAdapter().f();
                    } else if (childAt instanceof j58) {
                        ((j58) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof or) {
                        ((or) Q).getAdapter().f();
                    } else if (Q instanceof j58) {
                        ((j58) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof or) {
                        ((or) X).getAdapter().f();
                    } else if (X instanceof j58) {
                        ((j58) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof or) {
                        ((or) P).getAdapter().f();
                    } else if (P instanceof j58) {
                        ((j58) P).updateColors();
                    }
                }
                break;
            case 22:
                ((ftb) obj).R0();
                break;
            case 23:
                ((rzb) obj).X();
                break;
            default:
                ((t8c) obj).d();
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
