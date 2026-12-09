// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty0 b;

    public /* synthetic */ sy0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ty0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ty0Var.h = null;
                }
                dv7.e().k(dv7.m1, 512);
                break;
            case 1:
                ty0Var.E = 0.0f;
                vy0 vy0Var = ty0Var.H;
                vy0Var.b.setTranslationX(0.0f);
                vy0Var.c.invalidate();
                break;
            case 2:
                vy0 vy0Var2 = ty0Var.H;
                vy0Var2.M0 = true;
                vy0Var2.b.setTranslationX(ty0Var.getMeasuredWidth());
                vy0Var2.dismiss();
                vy0Var2.c.invalidate();
                break;
            default:
                vy0 vy0Var3 = ty0Var.H;
                vy0Var3.b.setTranslationY(0.0f);
                vy0Var3.b0();
                vy0Var3.j0(vy0Var3.b.getTranslationY());
                ty0Var.invalidate();
                break;
        }
    }
}
