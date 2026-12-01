// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e10 implements bub {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bub
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // bub
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s20) obj).z0();
                break;
            case 1:
                ig3 ig3Var = ((l71) obj).a0;
                if (ig3Var != null) {
                    ig3Var.o0(ctb.w0(null, ctb.h5, false));
                    break;
                }
                break;
            case 2:
                ((ov1) obj).wb();
                break;
            case 3:
                ((p52) obj).e0();
                break;
            case 4:
                ((he2) obj).h.f();
                break;
            case 5:
                p pVar = (p) obj;
                r7 r7Var = pVar.J;
                r7Var.setIconColor(ctb.v0(ctb.G6, pVar.e0));
                ctb.A1(ctb.v0(ctb.I5, pVar.e0), r7Var.getBackground());
                r7Var.O(ctb.v0(ctb.E8, pVar.e0), false);
                r7Var.O(ctb.v0(ctb.F8, pVar.e0), true);
                r7Var.I(ctb.v0(ctb.G8, pVar.e0));
                break;
            case 6:
                yk3 yk3Var = (yk3) obj;
                fk3 fk3Var = yk3Var.D0;
                if (fk3Var != null) {
                    r6 actionMode = fk3Var.getActionMode();
                    if (actionMode != null) {
                        aub.h(ctb.w8, yk3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = yk3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(yk3Var.getThemedColor(ctb.y8), PorterDuff.Mode.SRC_IN));
                        break;
                    }
                }
                break;
            case 7:
                ((c45) obj).w0();
                break;
            case 8:
                ((zu5) obj).Z(true);
                break;
            case 9:
                ((yk6) obj).O1();
                break;
            case 10:
                ((jn6) obj).c0();
                break;
            case 11:
                ((ja7) obj).b0();
                break;
            case 12:
                ((q88) obj).I0();
                break;
            case 13:
                ((ln8) obj).C0();
                break;
            case 14:
                ((PremiumPreviewFragment) obj).y0();
                break;
            case 15:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).F3();
                break;
            case 16:
                ((d99) obj).b.f();
                break;
            case 17:
                f2a f2aVar = ((fk3) obj).A0;
                if (f2aVar != null) {
                    f2aVar.setTextColor(ctb.w0(null, ctb.y8, false));
                    break;
                }
                break;
            case 18:
                ((Runnable) obj).run();
                break;
            case 19:
                ((v6b) obj).r0();
                break;
            case 20:
                ((t9b) obj).M0(false);
                break;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof nr) {
                        ((nr) childAt).getAdapter().f();
                    } else if (childAt instanceof t78) {
                        ((t78) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof nr) {
                        ((nr) Q).getAdapter().f();
                    } else if (Q instanceof t78) {
                        ((t78) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof nr) {
                        ((nr) X).getAdapter().f();
                    } else if (X instanceof t78) {
                        ((t78) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof nr) {
                        ((nr) P).getAdapter().f();
                    } else if (P instanceof t78) {
                        ((t78) P).updateColors();
                    }
                }
                break;
            case 22:
                ((svb) obj).R0();
                break;
            case 23:
                ((f2c) obj).Y();
                break;
            default:
                ((fbc) obj).d();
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
