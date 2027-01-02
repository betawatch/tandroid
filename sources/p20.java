// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.Components.q;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p20 implements gwe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gwe
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // gwe
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d40) obj).A0();
                break;
            case 1:
                vf3 vf3Var = ((b81) obj).d0;
                if (vf3Var != null) {
                    vf3Var.p0(eve.v0(null, eve.b5, false));
                    break;
                }
                break;
            case 2:
                ((ku1) obj).Ib();
                break;
            case 3:
                ((k42) obj).e0();
                break;
            case 4:
                ((vc2) obj).h.f();
                break;
            case 5:
                q qVar = (q) obj;
                t7 t7Var = qVar.M;
                t7Var.setIconColor(eve.u0(eve.A6, qVar.h0));
                eve.B1(eve.u0(eve.C5, qVar.h0), t7Var.getBackground());
                t7Var.P(eve.u0(eve.y8, qVar.h0), false);
                t7Var.P(eve.u0(eve.z8, qVar.h0), true);
                t7Var.J(eve.u0(eve.A8, qVar.h0));
                break;
            case 6:
                dk3 dk3Var = (dk3) obj;
                mj3 mj3Var = dk3Var.G0;
                if (mj3Var != null) {
                    t6 actionMode = mj3Var.getActionMode();
                    if (actionMode != null) {
                        fwe.h(eve.q8, dk3Var.getResourceProvider(), actionMode);
                    }
                    t7 speedItem = dk3Var.G0.getSpeedItem();
                    if (speedItem != null) {
                        speedItem.getIconView().setColorFilter(new PorterDuffColorFilter(dk3Var.getThemedColor(eve.s8), PorterDuff.Mode.SRC_IN));
                        break;
                    }
                }
                break;
            case 7:
                ((i45) obj).F0();
                break;
            case 8:
                ((qt5) obj).g0(true);
                break;
            case 9:
                ((pj6) obj).g2();
                break;
            case 10:
                ((ul6) obj).j0();
                break;
            case 11:
                ((o77) obj).i0();
                break;
            case 12:
                ((d78) obj).R0();
                break;
            case 13:
                ((el8) obj).D0();
                break;
            case 14:
                ((PremiumPreviewFragment) obj).H0();
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).d4();
                break;
            case 16:
                ((r59) obj).b.f();
                break;
            case 17:
                yw9 yw9Var = ((mj3) obj).D0;
                if (yw9Var != null) {
                    yw9Var.setTextColor(eve.v0(null, eve.s8, false));
                    break;
                }
                break;
            case 18:
                ((Runnable) obj).run();
                break;
            case 19:
                ((tza) obj).A0();
                break;
            case 20:
                ((i2b) obj).N0(false);
                break;
            case 21:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                for (int i = 0; i < themeActivity.b.getChildCount(); i++) {
                    View childAt = themeActivity.b.getChildAt(i);
                    if (childAt instanceof ct) {
                        ((ct) childAt).getAdapter().f();
                    } else if (childAt instanceof k68) {
                        ((k68) childAt).updateColors();
                    }
                }
                for (int i2 = 0; i2 < themeActivity.b.getCachedChildCount(); i2++) {
                    View S = themeActivity.b.S(i2);
                    if (S instanceof ct) {
                        ((ct) S).getAdapter().f();
                    } else if (S instanceof k68) {
                        ((k68) S).updateColors();
                    }
                }
                for (int i3 = 0; i3 < themeActivity.b.getHiddenChildCount(); i3++) {
                    View Z = themeActivity.b.Z(i3);
                    if (Z instanceof ct) {
                        ((ct) Z).getAdapter().f();
                    } else if (Z instanceof k68) {
                        ((k68) Z).updateColors();
                    }
                }
                for (int i4 = 0; i4 < themeActivity.b.getAttachedScrapChildCount(); i4++) {
                    View R = themeActivity.b.R(i4);
                    if (R instanceof ct) {
                        ((ct) R).getAdapter().f();
                    } else if (R instanceof k68) {
                        ((k68) R).updateColors();
                    }
                }
                break;
            case 22:
                ((oxe) obj).a1();
                break;
            case 23:
                ((e4f) obj).e0();
                break;
            default:
                ((ddf) obj).d();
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
