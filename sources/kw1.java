// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kw1 extends kb {
    public final /* synthetic */ lw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw1(lw1 lw1Var, lw1 lw1Var2) {
        super(lw1Var2);
        this.x = lw1Var;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        yx1 yx1Var = this.x.s0;
        hx5 parentLayout = yx1Var.getParentLayout();
        if (yx1Var.xb) {
            return false;
        }
        z = ((e) yx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        z2 = ((e) yx1Var).inBubbleMode;
        if (z2 || cn.E || parentLayout == null || yx1Var.Xa > 0 || System.currentTimeMillis() - yx1Var.ma < 250) {
            return false;
        }
        if ((yx1Var == parentLayout.getLastFragment() && ((ActionBarLayout) parentLayout).z()) || ((ActionBarLayout) parentLayout).n) {
            return false;
        }
        z3 = ((e) yx1Var).isPaused;
        if (z3 || !yx1Var.j6) {
            return false;
        }
        f71 f71Var = yx1Var.c2;
        if (f71Var != null && f71Var.isShowing()) {
            return false;
        }
        lu1 lu1Var = yx1Var.e0;
        return lu1Var == null || lu1Var.getTrendingStickersAlert() == null || !yx1Var.e0.getTrendingStickersAlert().isShowing();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        a aVar;
        ws5 ws5Var;
        lw1 lw1Var = this.x;
        yx1 yx1Var = lw1Var.s0;
        if (yx1Var.getParentLayout() == null || !((ActionBarLayout) yx1Var.getParentLayout()).n) {
            yx1Var.ba = f;
            f71 f71Var = yx1Var.c2;
            if (f71Var == null || !f71Var.isShowing()) {
                aVar = ((e) yx1Var).actionBar;
                aVar.setTranslationY(f);
                dv1 dv1Var = yx1Var.ec;
                if (dv1Var != null) {
                    dv1Var.setTranslationY(yx1Var.ba + (yx1Var.H1 != null ? r1.getCurrentHeight() : 0));
                }
                ws5 ws5Var2 = yx1Var.P1;
                if (ws5Var2 != null) {
                    ws5Var2.setTranslationY(f);
                }
                ws5 ws5Var3 = yx1Var.O1;
                if (ws5Var3 != null) {
                    ws5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = yx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                yx1Var.V.setTranslationY(f / 2.0f);
                int i = (int) f;
                yx1Var.q1.setBackgroundTranslation(i);
                s sVar = yx1Var.u3;
                if (sVar != null) {
                    sVar.A0 = 0.5f * f;
                    sVar.c0();
                }
                eb1 eb1Var = yx1Var.R2;
                if (eb1Var != null) {
                    xn0 xn0Var = (xn0) eb1Var.b;
                    xn0Var.u = f;
                    xn0Var.d.invalidate();
                }
                yx1Var.setFragmentPanTranslationOffset(i);
                yx1Var.T7();
                yx1Var.V7();
            } else {
                lw1Var.setNonNoveTranslation(f);
            }
            yx1Var.E0.invalidate();
            w51 w51Var = w51.x;
            if (w51Var != null && yx1Var.md != null) {
                w51Var.l();
            }
            if (cn.S1() && (yx1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) yx1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof gq3) {
                    gq3 gq3Var = (gq3) lastFragment;
                    gq3Var.A1 = f;
                    gq3Var.C5();
                }
            }
            ws5 ws5Var4 = yx1Var.L2;
            if (ws5Var4 != null && ws5Var4.c0) {
                ws5Var4.A(yx1Var.e0.getAudioVideoButtonContainer(), false);
            }
            fu1 fu1Var = yx1Var.q2;
            if (fu1Var == null || (ws5Var = fu1Var.E0) == null) {
                return;
            }
            ws5Var.B();
        }
    }

    @Override // kb
    public final void f() {
        my1 my1Var;
        yx1 yx1Var = this.x.s0;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null && (my1Var = lu1Var.y0) != null) {
            my1Var.run();
            lu1Var.y0 = null;
        }
        ws5 ws5Var = yx1Var.L2;
        if (ws5Var == null || !ws5Var.c0) {
            return;
        }
        ws5Var.A(yx1Var.e0.getAudioVideoButtonContainer(), false);
    }

    @Override // kb
    public final void g(boolean z) {
        iz1 iz1Var;
        yx1 yx1Var = this.x.s0;
        yx1Var.V4 = true;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            if (z && (iz1Var = lu1Var.c0) != null) {
                cn.r(iz1Var);
                lu1Var.c0.run();
            }
            dl1 dl1Var = lu1Var.d0;
            if (dl1Var != null) {
                cn.r(dl1Var);
                lu1Var.d0.run();
            }
        }
        ws5 ws5Var = yx1Var.y2;
        if (ws5Var != null) {
            ws5Var.f(false);
        }
        ws5 ws5Var2 = yx1Var.T1;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
    }

    @Override // kb
    public final int i() {
        lw1 lw1Var = this.x;
        yx1 yx1Var = lw1Var.s0;
        if (lw1Var.getKeyboardHeight() > cn.M(20.0f) || !yx1Var.e0.Z0()) {
            return 0;
        }
        return yx1Var.e0.getEmojiPadding();
    }
}
