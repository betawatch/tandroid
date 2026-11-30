// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc5 b;

    public /* synthetic */ kc5(mc5 mc5Var, byte b) {
        this.a = b;
        this.b = mc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                mc5Var.F = false;
                mc5Var.invalidate();
                break;
            case 1:
                lc5 lc5Var = mc5Var.b0;
                float f = mc5Var.W ? 0.0f : 1.0f;
                mc5Var.a0 = f;
                lc5Var.setAlpha(f);
                lc5Var.setVisibility(mc5Var.W ? 8 : 0);
                mc5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                mc5Var.H0 = null;
                ic5 ic5Var = mc5Var.a;
                ic5Var.setRotationY(0.0f);
                if (!mc5Var.I0) {
                    ic5Var.d.a();
                    break;
                }
                break;
            case 3:
                mc5Var.F = false;
                break;
            default:
                mc5Var.F = false;
                break;
        }
    }
}
