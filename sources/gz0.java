// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz0 b;

    public /* synthetic */ gz0(hz0 hz0Var, byte b) {
        this.a = b;
        this.b = hz0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hz0 hz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = hz0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hz0Var.h = null;
                }
                v18.e().k(v18.m1, 512);
                break;
            case 1:
                hz0Var.H = 0.0f;
                jz0 jz0Var = hz0Var.K;
                jz0Var.b.setTranslationX(0.0f);
                jz0Var.c.invalidate();
                break;
            case 2:
                jz0 jz0Var2 = hz0Var.K;
                jz0Var2.P0 = true;
                jz0Var2.b.setTranslationX(hz0Var.getMeasuredWidth());
                jz0Var2.dismiss();
                jz0Var2.c.invalidate();
                break;
            default:
                jz0 jz0Var3 = hz0Var.K;
                jz0Var3.b.setTranslationY(0.0f);
                jz0Var3.a0();
                jz0Var3.i0(jz0Var3.b.getTranslationY());
                hz0Var.invalidate();
                break;
        }
    }
}
