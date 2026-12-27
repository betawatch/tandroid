// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cw1 extends kb {
    public final /* synthetic */ dw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw1(dw1 dw1Var, dw1 dw1Var2) {
        super(dw1Var2);
        this.x = dw1Var;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        qx1 qx1Var = this.x.s0;
        ww5 parentLayout = qx1Var.getParentLayout();
        if (qx1Var.yb) {
            return false;
        }
        z = ((e) qx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        z2 = ((e) qx1Var).inBubbleMode;
        if (z2 || an.E || parentLayout == null || qx1Var.Ya > 0 || System.currentTimeMillis() - qx1Var.na < 250) {
            return false;
        }
        if ((qx1Var == parentLayout.getLastFragment() && ((ActionBarLayout) parentLayout).z()) || ((ActionBarLayout) parentLayout).n) {
            return false;
        }
        z3 = ((e) qx1Var).isPaused;
        if (z3 || !qx1Var.k6) {
            return false;
        }
        y61 y61Var = qx1Var.c2;
        if (y61Var != null && y61Var.isShowing()) {
            return false;
        }
        du1 du1Var = qx1Var.e0;
        return du1Var == null || du1Var.getTrendingStickersAlert() == null || !qx1Var.e0.getTrendingStickersAlert().isShowing();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        a aVar;
        ls5 ls5Var;
        dw1 dw1Var = this.x;
        qx1 qx1Var = dw1Var.s0;
        if (qx1Var.getParentLayout() == null || !((ActionBarLayout) qx1Var.getParentLayout()).n) {
            qx1Var.ca = f;
            y61 y61Var = qx1Var.c2;
            if (y61Var == null || !y61Var.isShowing()) {
                aVar = ((e) qx1Var).actionBar;
                aVar.setTranslationY(f);
                vu1 vu1Var = qx1Var.fc;
                if (vu1Var != null) {
                    vu1Var.setTranslationY(qx1Var.ca + (qx1Var.H1 != null ? r1.getCurrentHeight() : 0));
                }
                ls5 ls5Var2 = qx1Var.P1;
                if (ls5Var2 != null) {
                    ls5Var2.setTranslationY(f);
                }
                ls5 ls5Var3 = qx1Var.O1;
                if (ls5Var3 != null) {
                    ls5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = qx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                qx1Var.V.setTranslationY(f / 2.0f);
                int i = (int) f;
                qx1Var.q1.setBackgroundTranslation(i);
                s sVar = qx1Var.u3;
                if (sVar != null) {
                    sVar.A0 = 0.5f * f;
                    sVar.f0();
                }
                xa1 xa1Var = qx1Var.R2;
                if (xa1Var != null) {
                    tn0 tn0Var = (tn0) xa1Var.b;
                    tn0Var.u = f;
                    tn0Var.d.invalidate();
                }
                qx1Var.setFragmentPanTranslationOffset(i);
                qx1Var.W7();
                qx1Var.Y7();
            } else {
                dw1Var.setNonNoveTranslation(f);
            }
            qx1Var.E0.invalidate();
            p51 p51Var = p51.x;
            if (p51Var != null && qx1Var.nd != null) {
                p51Var.l();
            }
            if (an.S1() && (qx1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) qx1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof yp3) {
                    yp3 yp3Var = (yp3) lastFragment;
                    yp3Var.A1 = f;
                    yp3Var.C5();
                }
            }
            ls5 ls5Var4 = qx1Var.L2;
            if (ls5Var4 != null && ls5Var4.c0) {
                ls5Var4.A(qx1Var.e0.getAudioVideoButtonContainer(), false);
            }
            xt1 xt1Var = qx1Var.q2;
            if (xt1Var == null || (ls5Var = xt1Var.E0) == null) {
                return;
            }
            ls5Var.B();
        }
    }

    @Override // kb
    public final void f() {
        ey1 ey1Var;
        qx1 qx1Var = this.x.s0;
        du1 du1Var = qx1Var.e0;
        if (du1Var != null && (ey1Var = du1Var.y0) != null) {
            ey1Var.run();
            du1Var.y0 = null;
        }
        ls5 ls5Var = qx1Var.L2;
        if (ls5Var == null || !ls5Var.c0) {
            return;
        }
        ls5Var.A(qx1Var.e0.getAudioVideoButtonContainer(), false);
    }

    @Override // kb
    public final void g(boolean z) {
        az1 az1Var;
        qx1 qx1Var = this.x.s0;
        qx1Var.W4 = true;
        du1 du1Var = qx1Var.e0;
        if (du1Var != null) {
            if (z && (az1Var = du1Var.c0) != null) {
                an.r(az1Var);
                du1Var.c0.run();
            }
            wk1 wk1Var = du1Var.d0;
            if (wk1Var != null) {
                an.r(wk1Var);
                du1Var.d0.run();
            }
        }
        ls5 ls5Var = qx1Var.y2;
        if (ls5Var != null) {
            ls5Var.f(false);
        }
        ls5 ls5Var2 = qx1Var.T1;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
        }
    }

    @Override // kb
    public final int i() {
        dw1 dw1Var = this.x;
        qx1 qx1Var = dw1Var.s0;
        if (dw1Var.getKeyboardHeight() > an.M(20.0f) || !qx1Var.e0.Z0()) {
            return 0;
        }
        return qx1Var.e0.getEmojiPadding();
    }
}
