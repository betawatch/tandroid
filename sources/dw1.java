// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dw1 extends kb {
    public final /* synthetic */ ew1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw1(ew1 ew1Var, ew1 ew1Var2) {
        super(ew1Var2);
        this.x = ew1Var;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        rx1 rx1Var = this.x.s0;
        yw5 parentLayout = rx1Var.getParentLayout();
        if (rx1Var.yb) {
            return false;
        }
        z = ((e) rx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        z2 = ((e) rx1Var).inBubbleMode;
        if (z2 || an.E || parentLayout == null || rx1Var.Ya > 0 || System.currentTimeMillis() - rx1Var.na < 250) {
            return false;
        }
        if ((rx1Var == parentLayout.getLastFragment() && ((ActionBarLayout) parentLayout).z()) || ((ActionBarLayout) parentLayout).n) {
            return false;
        }
        z3 = ((e) rx1Var).isPaused;
        if (z3 || !rx1Var.k6) {
            return false;
        }
        z61 z61Var = rx1Var.c2;
        if (z61Var != null && z61Var.isShowing()) {
            return false;
        }
        eu1 eu1Var = rx1Var.e0;
        return eu1Var == null || eu1Var.getTrendingStickersAlert() == null || !rx1Var.e0.getTrendingStickersAlert().isShowing();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        a aVar;
        ns5 ns5Var;
        ew1 ew1Var = this.x;
        rx1 rx1Var = ew1Var.s0;
        if (rx1Var.getParentLayout() == null || !((ActionBarLayout) rx1Var.getParentLayout()).n) {
            rx1Var.ca = f;
            z61 z61Var = rx1Var.c2;
            if (z61Var == null || !z61Var.isShowing()) {
                aVar = ((e) rx1Var).actionBar;
                aVar.setTranslationY(f);
                wu1 wu1Var = rx1Var.fc;
                if (wu1Var != null) {
                    wu1Var.setTranslationY(rx1Var.ca + (rx1Var.H1 != null ? r1.getCurrentHeight() : 0));
                }
                ns5 ns5Var2 = rx1Var.P1;
                if (ns5Var2 != null) {
                    ns5Var2.setTranslationY(f);
                }
                ns5 ns5Var3 = rx1Var.O1;
                if (ns5Var3 != null) {
                    ns5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = rx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                rx1Var.V.setTranslationY(f / 2.0f);
                int i = (int) f;
                rx1Var.q1.setBackgroundTranslation(i);
                s sVar = rx1Var.u3;
                if (sVar != null) {
                    sVar.A0 = 0.5f * f;
                    sVar.f0();
                }
                ya1 ya1Var = rx1Var.R2;
                if (ya1Var != null) {
                    tn0 tn0Var = (tn0) ya1Var.b;
                    tn0Var.u = f;
                    tn0Var.d.invalidate();
                }
                rx1Var.setFragmentPanTranslationOffset(i);
                rx1Var.W7();
                rx1Var.Y7();
            } else {
                ew1Var.setNonNoveTranslation(f);
            }
            rx1Var.E0.invalidate();
            q51 q51Var = q51.x;
            if (q51Var != null && rx1Var.nd != null) {
                q51Var.l();
            }
            if (an.S1() && (rx1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) rx1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof zp3) {
                    zp3 zp3Var = (zp3) lastFragment;
                    zp3Var.A1 = f;
                    zp3Var.C5();
                }
            }
            ns5 ns5Var4 = rx1Var.L2;
            if (ns5Var4 != null && ns5Var4.c0) {
                ns5Var4.A(rx1Var.e0.getAudioVideoButtonContainer(), false);
            }
            yt1 yt1Var = rx1Var.q2;
            if (yt1Var == null || (ns5Var = yt1Var.E0) == null) {
                return;
            }
            ns5Var.B();
        }
    }

    @Override // kb
    public final void f() {
        fy1 fy1Var;
        rx1 rx1Var = this.x.s0;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null && (fy1Var = eu1Var.y0) != null) {
            fy1Var.run();
            eu1Var.y0 = null;
        }
        ns5 ns5Var = rx1Var.L2;
        if (ns5Var == null || !ns5Var.c0) {
            return;
        }
        ns5Var.A(rx1Var.e0.getAudioVideoButtonContainer(), false);
    }

    @Override // kb
    public final void g(boolean z) {
        bz1 bz1Var;
        rx1 rx1Var = this.x.s0;
        rx1Var.W4 = true;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            if (z && (bz1Var = eu1Var.c0) != null) {
                an.r(bz1Var);
                eu1Var.c0.run();
            }
            xk1 xk1Var = eu1Var.d0;
            if (xk1Var != null) {
                an.r(xk1Var);
                eu1Var.d0.run();
            }
        }
        ns5 ns5Var = rx1Var.y2;
        if (ns5Var != null) {
            ns5Var.f(false);
        }
        ns5 ns5Var2 = rx1Var.T1;
        if (ns5Var2 != null) {
            ns5Var2.f(true);
        }
    }

    @Override // kb
    public final int i() {
        ew1 ew1Var = this.x;
        rx1 rx1Var = ew1Var.s0;
        if (ew1Var.getKeyboardHeight() > an.M(20.0f) || !rx1Var.e0.Z0()) {
            return 0;
        }
        return rx1Var.e0.getEmojiPadding();
    }
}
