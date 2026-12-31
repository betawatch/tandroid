// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rt1 extends kb {
    public final /* synthetic */ st1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt1(st1 st1Var, st1 st1Var2) {
        super(st1Var2);
        this.x = st1Var;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        wu1 wu1Var = this.x.s0;
        fo5 parentLayout = wu1Var.getParentLayout();
        if (wu1Var.yb) {
            return false;
        }
        z = ((e) wu1Var).inPreviewMode;
        if (z) {
            return false;
        }
        z2 = ((e) wu1Var).inBubbleMode;
        if (z2 || pm.E || parentLayout == null || wu1Var.Ya > 0 || System.currentTimeMillis() - wu1Var.na < 250) {
            return false;
        }
        if ((wu1Var == parentLayout.getLastFragment() && ((ActionBarLayout) parentLayout).z()) || ((ActionBarLayout) parentLayout).n) {
            return false;
        }
        z3 = ((e) wu1Var).isPaused;
        if (z3 || !wu1Var.k6) {
            return false;
        }
        l51 l51Var = wu1Var.c2;
        if (l51Var != null && l51Var.isShowing()) {
            return false;
        }
        xr1 xr1Var = wu1Var.e0;
        return xr1Var == null || xr1Var.getTrendingStickersAlert() == null || !wu1Var.e0.getTrendingStickersAlert().isShowing();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        a aVar;
        wj5 wj5Var;
        st1 st1Var = this.x;
        wu1 wu1Var = st1Var.s0;
        if (wu1Var.getParentLayout() == null || !((ActionBarLayout) wu1Var.getParentLayout()).n) {
            wu1Var.ca = f;
            l51 l51Var = wu1Var.c2;
            if (l51Var == null || !l51Var.isShowing()) {
                aVar = ((e) wu1Var).actionBar;
                aVar.setTranslationY(f);
                ms1 ms1Var = wu1Var.fc;
                if (ms1Var != null) {
                    ms1Var.setTranslationY(wu1Var.ca + (wu1Var.H1 != null ? r1.getCurrentHeight() : 0));
                }
                wj5 wj5Var2 = wu1Var.P1;
                if (wj5Var2 != null) {
                    wj5Var2.setTranslationY(f);
                }
                wj5 wj5Var3 = wu1Var.O1;
                if (wj5Var3 != null) {
                    wj5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = wu1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                wu1Var.V.setTranslationY(f / 2.0f);
                int i = (int) f;
                wu1Var.q1.setBackgroundTranslation(i);
                s sVar = wu1Var.u3;
                if (sVar != null) {
                    sVar.B0 = 0.5f * f;
                    sVar.f0();
                }
                i91 i91Var = wu1Var.R2;
                if (i91Var != null) {
                    rm0 rm0Var = (rm0) i91Var.b;
                    rm0Var.u = f;
                    rm0Var.d.invalidate();
                }
                wu1Var.setFragmentPanTranslationOffset(i);
                wu1Var.W7();
                wu1Var.Y7();
            } else {
                st1Var.setNonNoveTranslation(f);
            }
            wu1Var.E0.invalidate();
            c41 c41Var = c41.x;
            if (c41Var != null && wu1Var.nd != null) {
                c41Var.l();
            }
            if (pm.S1() && (wu1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) wu1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof jl3) {
                    jl3 jl3Var = (jl3) lastFragment;
                    jl3Var.A1 = f;
                    jl3Var.E5();
                }
            }
            wj5 wj5Var4 = wu1Var.L2;
            if (wj5Var4 != null && wj5Var4.c0) {
                wj5Var4.A(wu1Var.e0.getAudioVideoButtonContainer(), false);
            }
            sr1 sr1Var = wu1Var.q2;
            if (sr1Var == null || (wj5Var = sr1Var.E0) == null) {
                return;
            }
            wj5Var.B();
        }
    }

    @Override // kb
    public final void f() {
        jv1 jv1Var;
        wu1 wu1Var = this.x.s0;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null && (jv1Var = xr1Var.y0) != null) {
            jv1Var.run();
            xr1Var.y0 = null;
        }
        wj5 wj5Var = wu1Var.L2;
        if (wj5Var == null || !wj5Var.c0) {
            return;
        }
        wj5Var.A(wu1Var.e0.getAudioVideoButtonContainer(), false);
    }

    @Override // kb
    public final void g(boolean z) {
        fw1 fw1Var;
        wu1 wu1Var = this.x.s0;
        wu1Var.W4 = true;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            if (z && (fw1Var = xr1Var.c0) != null) {
                pm.r(fw1Var);
                xr1Var.c0.run();
            }
            xi1 xi1Var = xr1Var.d0;
            if (xi1Var != null) {
                pm.r(xi1Var);
                xr1Var.d0.run();
            }
        }
        wj5 wj5Var = wu1Var.y2;
        if (wj5Var != null) {
            wj5Var.f(false);
        }
        wj5 wj5Var2 = wu1Var.T1;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
    }

    @Override // kb
    public final int i() {
        st1 st1Var = this.x;
        wu1 wu1Var = st1Var.s0;
        if (st1Var.getKeyboardHeight() > pm.M(20.0f) || !wu1Var.e0.a1()) {
            return 0;
        }
        return wu1Var.e0.getEmojiPadding();
    }
}
