// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ou1 extends ib {
    public final /* synthetic */ pu1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou1(pu1 pu1Var, pu1 pu1Var2) {
        super(pu1Var2);
        this.x = pu1Var;
    }

    @Override // ib
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        yv1 yv1Var = this.x.s0;
        jr5 parentLayout = yv1Var.getParentLayout();
        if (yv1Var.yb) {
            return false;
        }
        z = ((e) yv1Var).inPreviewMode;
        if (z) {
            return false;
        }
        z2 = ((e) yv1Var).inBubbleMode;
        if (z2 || nm.E || parentLayout == null || yv1Var.Ya > 0 || System.currentTimeMillis() - yv1Var.na < 250) {
            return false;
        }
        if ((yv1Var == parentLayout.getLastFragment() && ((ActionBarLayout) parentLayout).z()) || ((ActionBarLayout) parentLayout).n) {
            return false;
        }
        z3 = ((e) yv1Var).isPaused;
        if (z3 || !yv1Var.k6) {
            return false;
        }
        w51 w51Var = yv1Var.c2;
        if (w51Var != null && w51Var.isShowing()) {
            return false;
        }
        rs1 rs1Var = yv1Var.e0;
        return rs1Var == null || rs1Var.getTrendingStickersAlert() == null || !yv1Var.e0.getTrendingStickersAlert().isShowing();
    }

    @Override // ib
    public final void e(float f, float f2, boolean z) {
        a aVar;
        ym5 ym5Var;
        pu1 pu1Var = this.x;
        yv1 yv1Var = pu1Var.s0;
        if (yv1Var.getParentLayout() == null || !((ActionBarLayout) yv1Var.getParentLayout()).n) {
            yv1Var.ca = f;
            w51 w51Var = yv1Var.c2;
            if (w51Var == null || !w51Var.isShowing()) {
                aVar = ((e) yv1Var).actionBar;
                aVar.setTranslationY(f);
                it1 it1Var = yv1Var.fc;
                if (it1Var != null) {
                    it1Var.setTranslationY(yv1Var.ca + (yv1Var.H1 != null ? r1.getCurrentHeight() : 0));
                }
                ym5 ym5Var2 = yv1Var.P1;
                if (ym5Var2 != null) {
                    ym5Var2.setTranslationY(f);
                }
                ym5 ym5Var3 = yv1Var.O1;
                if (ym5Var3 != null) {
                    ym5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = yv1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                yv1Var.V.setTranslationY(f / 2.0f);
                int i = (int) f;
                yv1Var.q1.setBackgroundTranslation(i);
                s sVar = yv1Var.u3;
                if (sVar != null) {
                    sVar.A0 = 0.5f * f;
                    sVar.f0();
                }
                t91 t91Var = yv1Var.R2;
                if (t91Var != null) {
                    xm0 xm0Var = (xm0) t91Var.b;
                    xm0Var.u = f;
                    xm0Var.d.invalidate();
                }
                yv1Var.setFragmentPanTranslationOffset(i);
                yv1Var.W7();
                yv1Var.Y7();
            } else {
                pu1Var.setNonNoveTranslation(f);
            }
            yv1Var.E0.invalidate();
            n41 n41Var = n41.x;
            if (n41Var != null && yv1Var.nd != null) {
                n41Var.l();
            }
            if (nm.S1() && (yv1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) yv1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof zm3) {
                    zm3 zm3Var = (zm3) lastFragment;
                    zm3Var.A1 = f;
                    zm3Var.C5();
                }
            }
            ym5 ym5Var4 = yv1Var.L2;
            if (ym5Var4 != null && ym5Var4.c0) {
                ym5Var4.A(yv1Var.e0.getAudioVideoButtonContainer(), false);
            }
            ls1 ls1Var = yv1Var.q2;
            if (ls1Var == null || (ym5Var = ls1Var.E0) == null) {
                return;
            }
            ym5Var.B();
        }
    }

    @Override // ib
    public final void f() {
        lw1 lw1Var;
        yv1 yv1Var = this.x.s0;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null && (lw1Var = rs1Var.y0) != null) {
            lw1Var.run();
            rs1Var.y0 = null;
        }
        ym5 ym5Var = yv1Var.L2;
        if (ym5Var == null || !ym5Var.c0) {
            return;
        }
        ym5Var.A(yv1Var.e0.getAudioVideoButtonContainer(), false);
    }

    @Override // ib
    public final void g(boolean z) {
        hx1 hx1Var;
        yv1 yv1Var = this.x.s0;
        yv1Var.W4 = true;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            if (z && (hx1Var = rs1Var.c0) != null) {
                nm.r(hx1Var);
                rs1Var.c0.run();
            }
            nj1 nj1Var = rs1Var.d0;
            if (nj1Var != null) {
                nm.r(nj1Var);
                rs1Var.d0.run();
            }
        }
        ym5 ym5Var = yv1Var.y2;
        if (ym5Var != null) {
            ym5Var.f(false);
        }
        ym5 ym5Var2 = yv1Var.T1;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
    }

    @Override // ib
    public final int i() {
        pu1 pu1Var = this.x;
        yv1 yv1Var = pu1Var.s0;
        if (pu1Var.getKeyboardHeight() > nm.M(20.0f) || !yv1Var.e0.Z0()) {
            return 0;
        }
        return yv1Var.e0.getEmojiPadding();
    }
}
