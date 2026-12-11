// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uu1 extends jb {
    public final /* synthetic */ vu1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu1(vu1 vu1Var, vu1 vu1Var2) {
        super(vu1Var2);
        this.x = vu1Var;
    }

    @Override // jb
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        hw1 hw1Var = this.x.n0;
        iq5 parentLayout = hw1Var.getParentLayout();
        if (hw1Var.sb) {
            return false;
        }
        z = ((e) hw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        z2 = ((e) hw1Var).inBubbleMode;
        if (z2 || am.E || parentLayout == null || hw1Var.Sa > 0 || System.currentTimeMillis() - hw1Var.ha < 250) {
            return false;
        }
        if ((hw1Var == parentLayout.getLastFragment() && ((ActionBarLayout) parentLayout).y()) || ((ActionBarLayout) parentLayout).n) {
            return false;
        }
        z3 = ((e) hw1Var).isPaused;
        if (z3 || !hw1Var.f6) {
            return false;
        }
        o51 o51Var = hw1Var.Y1;
        if (o51Var != null && o51Var.isShowing()) {
            return false;
        }
        ws1 ws1Var = hw1Var.a0;
        return ws1Var == null || ws1Var.getTrendingStickersAlert() == null || !hw1Var.a0.getTrendingStickersAlert().isShowing();
    }

    @Override // jb
    public final void e(float f, float f2, boolean z) {
        a aVar;
        xl5 xl5Var;
        vu1 vu1Var = this.x;
        hw1 hw1Var = vu1Var.n0;
        if (hw1Var.getParentLayout() == null || !((ActionBarLayout) hw1Var.getParentLayout()).n) {
            hw1Var.V9 = f;
            hw1Var.W9 = f2;
            o51 o51Var = hw1Var.Y1;
            if (o51Var == null || !o51Var.isShowing()) {
                aVar = ((e) hw1Var).actionBar;
                aVar.setTranslationY(f);
                nt1 nt1Var = hw1Var.Zb;
                if (nt1Var != null) {
                    nt1Var.setTranslationY(hw1Var.V9 + (hw1Var.D1 != null ? r1.getCurrentHeight() : 0));
                }
                xl5 xl5Var2 = hw1Var.L1;
                if (xl5Var2 != null) {
                    xl5Var2.setTranslationY(f);
                }
                xl5 xl5Var3 = hw1Var.K1;
                if (xl5Var3 != null) {
                    xl5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = hw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                hw1Var.R.setTranslationY(f / 2.0f);
                int i = (int) f;
                hw1Var.m1.setBackgroundTranslation(i);
                r rVar = hw1Var.q3;
                if (rVar != null) {
                    float f3 = 0.5f * f;
                    rVar.y0 = f3;
                    rVar.w.setTranslationY(rVar.z0 + f3);
                }
                k91 k91Var = hw1Var.N2;
                if (k91Var != null) {
                    gm0 gm0Var = (gm0) k91Var.b;
                    gm0Var.u = f;
                    gm0Var.d.invalidate();
                }
                hw1Var.setFragmentPanTranslationOffset(i);
                hw1Var.O7();
                hw1Var.Q7();
            } else {
                vu1Var.setNonNoveTranslation(f);
            }
            hw1Var.A0.invalidate();
            e41 e41Var = e41.x;
            if (e41Var != null && hw1Var.fd != null) {
                e41Var.l();
            }
            if (am.R1() && (hw1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) hw1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof am3) {
                    am3 am3Var = (am3) lastFragment;
                    am3Var.x1 = f;
                    am3Var.v5();
                }
            }
            xl5 xl5Var4 = hw1Var.H2;
            if (xl5Var4 != null && xl5Var4.W) {
                xl5Var4.y(hw1Var.a0.getAudioVideoButtonContainer(), false);
            }
            qs1 qs1Var = hw1Var.m2;
            if (qs1Var == null || (xl5Var = qs1Var.B0) == null) {
                return;
            }
            xl5Var.z();
        }
    }

    @Override // jb
    public final void f() {
        uw1 uw1Var;
        hw1 hw1Var = this.x.n0;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null && (uw1Var = ws1Var.v0) != null) {
            uw1Var.run();
            ws1Var.v0 = null;
        }
        xl5 xl5Var = hw1Var.H2;
        if (xl5Var == null || !xl5Var.W) {
            return;
        }
        xl5Var.y(hw1Var.a0.getAudioVideoButtonContainer(), false);
    }

    @Override // jb
    public final void g(boolean z) {
        mx1 mx1Var;
        hw1 hw1Var = this.x.n0;
        hw1Var.R4 = true;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            if (z && (mx1Var = ws1Var.W) != null) {
                am.r(mx1Var);
                ws1Var.W.run();
            }
            ek1 ek1Var = ws1Var.a0;
            if (ek1Var != null) {
                am.r(ek1Var);
                ws1Var.a0.run();
            }
        }
        xl5 xl5Var = hw1Var.u2;
        if (xl5Var != null) {
            xl5Var.f(false);
        }
        xl5 xl5Var2 = hw1Var.P1;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
    }

    @Override // jb
    public final int i() {
        vu1 vu1Var = this.x;
        hw1 hw1Var = vu1Var.n0;
        if (vu1Var.getKeyboardHeight() > am.M(20.0f) || !hw1Var.a0.T0()) {
            return 0;
        }
        return hw1Var.a0.getEmojiPadding();
    }
}
