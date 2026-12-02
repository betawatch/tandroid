// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy0 b;

    public /* synthetic */ hy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = iy0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    iy0Var.h = null;
                }
                es7.e().k(100, 512);
                break;
            case 1:
                iy0Var.E = 0.0f;
                ky0 ky0Var = iy0Var.H;
                ky0Var.b.setTranslationX(0.0f);
                ky0Var.c.invalidate();
                break;
            case 2:
                ky0 ky0Var2 = iy0Var.H;
                ky0Var2.M0 = true;
                ky0Var2.b.setTranslationX(iy0Var.getMeasuredWidth());
                ky0Var2.dismiss();
                ky0Var2.c.invalidate();
                break;
            default:
                ky0 ky0Var3 = iy0Var.H;
                ky0Var3.b.setTranslationY(0.0f);
                ky0Var3.b0();
                ky0Var3.j0(ky0Var3.b.getTranslationY());
                iy0Var.invalidate();
                break;
        }
    }
}
