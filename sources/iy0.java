// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy0 b;

    public /* synthetic */ iy0(jy0 jy0Var, byte b) {
        this.a = b;
        this.b = jy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jy0 jy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jy0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jy0Var.h = null;
                }
                es7.e().k(100, 512);
                break;
            case 1:
                jy0Var.E = 0.0f;
                ly0 ly0Var = jy0Var.H;
                ly0Var.b.setTranslationX(0.0f);
                ly0Var.c.invalidate();
                break;
            case 2:
                ly0 ly0Var2 = jy0Var.H;
                ly0Var2.M0 = true;
                ly0Var2.b.setTranslationX(jy0Var.getMeasuredWidth());
                ly0Var2.dismiss();
                ly0Var2.c.invalidate();
                break;
            default:
                ly0 ly0Var3 = jy0Var.H;
                ly0Var3.b.setTranslationY(0.0f);
                ly0Var3.b0();
                ly0Var3.j0(ly0Var3.b.getTranslationY());
                jy0Var.invalidate();
                break;
        }
    }
}
