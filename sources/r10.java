// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r10 implements vub {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vub
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // vub
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f30) obj).z0();
                break;
            case 1:
                bh3 bh3Var = ((x71) obj).a0;
                if (bh3Var != null) {
                    bh3Var.o0(wtb.w0(null, wtb.h5, false));
                    break;
                }
                break;
            case 2:
                ((bw1) obj).xb();
                break;
            case 3:
                ((c62) obj).e0();
                break;
            case 4:
                ((ue2) obj).h.f();
                break;
            case 5:
                p pVar = (p) obj;
                r7 r7Var = pVar.J;
                r7Var.setIconColor(wtb.v0(wtb.G6, pVar.e0));
                wtb.A1(wtb.v0(wtb.I5, pVar.e0), r7Var.getBackground());
                r7Var.O(wtb.v0(wtb.E8, pVar.e0), false);
                r7Var.O(wtb.v0(wtb.F8, pVar.e0), true);
                r7Var.I(wtb.v0(wtb.G8, pVar.e0));
                break;
            case 6:
                rl3 rl3Var = (rl3) obj;
                yk3 yk3Var = rl3Var.D0;
                if (yk3Var != null) {
                    r6 actionMode = yk3Var.getActionMode();
                    if (actionMode != null) {
                        uub.h(wtb.w8, rl3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = rl3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(rl3Var.getThemedColor(wtb.y8), PorterDuff.Mode.SRC_IN));
                        break;
                    }
                }
                break;
            case 7:
                ((v45) obj).x0();
                break;
            case 8:
                ((sv5) obj).a0(true);
                break;
            case 9:
                ((rl6) obj).P1();
                break;
            case 10:
                ((bo6) obj).d0();
                break;
            case 11:
                ((bb7) obj).c0();
                break;
            case 12:
                ((g98) obj).J0();
                break;
            case 13:
                ((ao8) obj).C0();
                break;
            case 14:
                ((PremiumPreviewFragment) obj).z0();
                break;
            case 15:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).G3();
                break;
            case 16:
                ((v99) obj).b.f();
                break;
            case 17:
                v2a v2aVar = ((yk3) obj).A0;
                if (v2aVar != null) {
                    v2aVar.setTextColor(wtb.w0(null, wtb.y8, false));
                    break;
                }
                break;
            case 18:
                ((Runnable) obj).run();
                break;
            case 19:
                ((o7b) obj).s0();
                break;
            case 20:
                ((mab) obj).M0(false);
                break;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof as) {
                        ((as) childAt).getAdapter().f();
                    } else if (childAt instanceof j88) {
                        ((j88) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof as) {
                        ((as) Q).getAdapter().f();
                    } else if (Q instanceof j88) {
                        ((j88) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof as) {
                        ((as) X).getAdapter().f();
                    } else if (X instanceof j88) {
                        ((j88) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof as) {
                        ((as) P).getAdapter().f();
                    } else if (P instanceof j88) {
                        ((j88) P).updateColors();
                    }
                }
                break;
            case 22:
                ((mwb) obj).S0();
                break;
            case 23:
                ((z2c) obj).Z();
                break;
            default:
                ((acc) obj).d();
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
