// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a01 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b01 b;

    public /* synthetic */ a01(b01 b01Var, byte b) {
        this.a = b;
        this.b = b01Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b01 b01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b01Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b01Var.h = null;
                }
                e38.e().k(e38.m1, 512);
                break;
            case 1:
                b01Var.H = 0.0f;
                d01 d01Var = b01Var.K;
                d01Var.b.setTranslationX(0.0f);
                d01Var.c.invalidate();
                break;
            case 2:
                d01 d01Var2 = b01Var.K;
                d01Var2.P0 = true;
                d01Var2.b.setTranslationX(b01Var.getMeasuredWidth());
                d01Var2.dismiss();
                d01Var2.c.invalidate();
                break;
            default:
                d01 d01Var3 = b01Var.K;
                d01Var3.b.setTranslationY(0.0f);
                d01Var3.b0();
                d01Var3.k0(d01Var3.b.getTranslationY());
                b01Var.invalidate();
                break;
        }
    }
}
