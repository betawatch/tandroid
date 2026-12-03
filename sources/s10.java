// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.p;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s10 implements vub {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s10(Object obj, byte b) {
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
                ((g30) obj).z0();
                break;
            case 1:
                ch3 ch3Var = ((y71) obj).a0;
                if (ch3Var != null) {
                    ch3Var.o0(wtb.w0(null, wtb.h5, false));
                    break;
                }
                break;
            case 2:
                ((cw1) obj).xb();
                break;
            case 3:
                ((d62) obj).e0();
                break;
            case 4:
                ((ve2) obj).h.f();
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
                sl3 sl3Var = (sl3) obj;
                zk3 zk3Var = sl3Var.D0;
                if (zk3Var != null) {
                    r6 actionMode = zk3Var.getActionMode();
                    if (actionMode != null) {
                        uub.h(wtb.w8, sl3Var.getResourceProvider(), actionMode);
                    }
                    r7 speedItem = sl3Var.D0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(sl3Var.getThemedColor(wtb.y8), PorterDuff.Mode.SRC_IN));
                        break;
                    }
                }
                break;
            case 7:
                ((x45) obj).x0();
                break;
            case 8:
                ((uv5) obj).a0(true);
                break;
            case 9:
                ((tl6) obj).P1();
                break;
            case 10:
                ((do6) obj).d0();
                break;
            case 11:
                ((db7) obj).c0();
                break;
            case 12:
                ((h98) obj).J0();
                break;
            case 13:
                ((bo8) obj).C0();
                break;
            case 14:
                ((PremiumPreviewFragment) obj).z0();
                break;
            case 15:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).G3();
                break;
            case 16:
                ((x99) obj).b.f();
                break;
            case 17:
                w2a w2aVar = ((zk3) obj).A0;
                if (w2aVar != null) {
                    w2aVar.setTextColor(wtb.w0(null, wtb.y8, false));
                    break;
                }
                break;
            case 18:
                ((Runnable) obj).run();
                break;
            case 19:
                ((p7b) obj).s0();
                break;
            case 20:
                ((nab) obj).M0(false);
                break;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof bs) {
                        ((bs) childAt).getAdapter().f();
                    } else if (childAt instanceof k88) {
                        ((k88) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View Q = themeActivity.b.Q(i2);
                    if (Q instanceof bs) {
                        ((bs) Q).getAdapter().f();
                    } else if (Q instanceof k88) {
                        ((k88) Q).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View X = themeActivity.b.X(i3);
                    if (X instanceof bs) {
                        ((bs) X).getAdapter().f();
                    } else if (X instanceof k88) {
                        ((k88) X).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View P = themeActivity.b.P(i4);
                    if (P instanceof bs) {
                        ((bs) P).getAdapter().f();
                    } else if (P instanceof k88) {
                        ((k88) P).updateColors();
                    }
                }
                break;
            case 22:
                ((mwb) obj).S0();
                break;
            case 23:
                ((a3c) obj).Z();
                break;
            default:
                ((bcc) obj).d();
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
