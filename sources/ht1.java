// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ht1 extends kb {
    public final /* synthetic */ it1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht1(it1 it1Var, it1 it1Var2) {
        super(it1Var2);
        this.x = it1Var;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        ku1 ku1Var = this.x.s0;
        hm5 parentLayout = ku1Var.getParentLayout();
        if (ku1Var.yb) {
            return false;
        }
        z = ((e) ku1Var).inPreviewMode;
        if (z) {
            return false;
        }
        z2 = ((e) ku1Var).inBubbleMode;
        if (z2 || pm.E || parentLayout == null || ku1Var.Ya > 0 || System.currentTimeMillis() - ku1Var.na < 250) {
            return false;
        }
        if ((ku1Var == parentLayout.getLastFragment() && ((ActionBarLayout) parentLayout).z()) || ((ActionBarLayout) parentLayout).n) {
            return false;
        }
        z3 = ((e) ku1Var).isPaused;
        if (z3 || !ku1Var.k6) {
            return false;
        }
        f51 f51Var = ku1Var.c2;
        if (f51Var != null && f51Var.isShowing()) {
            return false;
        }
        pr1 pr1Var = ku1Var.e0;
        return pr1Var == null || pr1Var.getTrendingStickersAlert() == null || !ku1Var.e0.getTrendingStickersAlert().isShowing();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        a aVar;
        yh5 yh5Var;
        it1 it1Var = this.x;
        ku1 ku1Var = it1Var.s0;
        if (ku1Var.getParentLayout() == null || !((ActionBarLayout) ku1Var.getParentLayout()).n) {
            ku1Var.ca = f;
            f51 f51Var = ku1Var.c2;
            if (f51Var == null || !f51Var.isShowing()) {
                aVar = ((e) ku1Var).actionBar;
                aVar.setTranslationY(f);
                es1 es1Var = ku1Var.fc;
                if (es1Var != null) {
                    es1Var.setTranslationY(ku1Var.ca + (ku1Var.H1 != null ? r1.getCurrentHeight() : 0));
                }
                yh5 yh5Var2 = ku1Var.P1;
                if (yh5Var2 != null) {
                    yh5Var2.setTranslationY(f);
                }
                yh5 yh5Var3 = ku1Var.O1;
                if (yh5Var3 != null) {
                    yh5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = ku1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                ku1Var.V.setTranslationY(f / 2.0f);
                int i = (int) f;
                ku1Var.q1.setBackgroundTranslation(i);
                s sVar = ku1Var.u3;
                if (sVar != null) {
                    sVar.B0 = 0.5f * f;
                    sVar.f0();
                }
                c91 c91Var = ku1Var.R2;
                if (c91Var != null) {
                    om0 om0Var = (om0) c91Var.b;
                    om0Var.u = f;
                    om0Var.d.invalidate();
                }
                ku1Var.setFragmentPanTranslationOffset(i);
                ku1Var.W7();
                ku1Var.Y7();
            } else {
                it1Var.setNonNoveTranslation(f);
            }
            ku1Var.E0.invalidate();
            w31 w31Var = w31.x;
            if (w31Var != null && ku1Var.nd != null) {
                w31Var.l();
            }
            if (pm.S1() && (ku1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) ku1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof dk3) {
                    dk3 dk3Var = (dk3) lastFragment;
                    dk3Var.A1 = f;
                    dk3Var.E5();
                }
            }
            yh5 yh5Var4 = ku1Var.L2;
            if (yh5Var4 != null && yh5Var4.c0) {
                yh5Var4.A(ku1Var.e0.getAudioVideoButtonContainer(), false);
            }
            kr1 kr1Var = ku1Var.q2;
            if (kr1Var == null || (yh5Var = kr1Var.E0) == null) {
                return;
            }
            yh5Var.B();
        }
    }

    @Override // kb
    public final void f() {
        xu1 xu1Var;
        ku1 ku1Var = this.x.s0;
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null && (xu1Var = pr1Var.y0) != null) {
            xu1Var.run();
            pr1Var.y0 = null;
        }
        yh5 yh5Var = ku1Var.L2;
        if (yh5Var == null || !yh5Var.c0) {
            return;
        }
        yh5Var.A(ku1Var.e0.getAudioVideoButtonContainer(), false);
    }

    @Override // kb
    public final void g(boolean z) {
        tv1 tv1Var;
        ku1 ku1Var = this.x.s0;
        ku1Var.W4 = true;
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null) {
            if (z && (tv1Var = pr1Var.c0) != null) {
                pm.r(tv1Var);
                pr1Var.c0.run();
            }
            qi1 qi1Var = pr1Var.d0;
            if (qi1Var != null) {
                pm.r(qi1Var);
                pr1Var.d0.run();
            }
        }
        yh5 yh5Var = ku1Var.y2;
        if (yh5Var != null) {
            yh5Var.f(false);
        }
        yh5 yh5Var2 = ku1Var.T1;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
        }
    }

    @Override // kb
    public final int i() {
        it1 it1Var = this.x;
        ku1 ku1Var = it1Var.s0;
        if (it1Var.getKeyboardHeight() > pm.M(20.0f) || !ku1Var.e0.a1()) {
            return 0;
        }
        return ku1Var.e0.getEmojiPadding();
    }
}
