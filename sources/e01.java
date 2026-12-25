// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e01 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f01 b;

    public /* synthetic */ e01(f01 f01Var, byte b) {
        this.a = b;
        this.b = f01Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f01 f01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f01Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f01Var.h = null;
                }
                v28.e().k(v28.m1, 512);
                break;
            case 1:
                f01Var.H = 0.0f;
                h01 h01Var = f01Var.K;
                h01Var.b.setTranslationX(0.0f);
                h01Var.c.invalidate();
                break;
            case 2:
                h01 h01Var2 = f01Var.K;
                h01Var2.P0 = true;
                h01Var2.b.setTranslationX(f01Var.getMeasuredWidth());
                h01Var2.dismiss();
                h01Var2.c.invalidate();
                break;
            default:
                h01 h01Var3 = f01Var.K;
                h01Var3.b.setTranslationY(0.0f);
                h01Var3.b0();
                h01Var3.j0(h01Var3.b.getTranslationY());
                f01Var.invalidate();
                break;
        }
    }
}
