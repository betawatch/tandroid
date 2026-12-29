// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class az0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz0 b;

    public /* synthetic */ az0(bz0 bz0Var, byte b) {
        this.a = b;
        this.b = bz0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bz0 bz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bz0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bz0Var.h = null;
                }
                ex7.e().k(ex7.m1, 512);
                break;
            case 1:
                bz0Var.H = 0.0f;
                dz0 dz0Var = bz0Var.K;
                dz0Var.b.setTranslationX(0.0f);
                dz0Var.c.invalidate();
                break;
            case 2:
                dz0 dz0Var2 = bz0Var.K;
                dz0Var2.P0 = true;
                dz0Var2.b.setTranslationX(bz0Var.getMeasuredWidth());
                dz0Var2.dismiss();
                dz0Var2.c.invalidate();
                break;
            default:
                dz0 dz0Var3 = bz0Var.K;
                dz0Var3.b.setTranslationY(0.0f);
                dz0Var3.c0();
                dz0Var3.k0(dz0Var3.b.getTranslationY());
                bz0Var.invalidate();
                break;
        }
    }
}
