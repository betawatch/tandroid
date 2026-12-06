// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ny0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy0 b;

    public /* synthetic */ ny0(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = oy0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    oy0Var.h = null;
                }
                yt7.e().k(yt7.m1, 512);
                break;
            case 1:
                oy0Var.E = 0.0f;
                qy0 qy0Var = oy0Var.H;
                qy0Var.b.setTranslationX(0.0f);
                qy0Var.c.invalidate();
                break;
            case 2:
                qy0 qy0Var2 = oy0Var.H;
                qy0Var2.M0 = true;
                qy0Var2.b.setTranslationX(oy0Var.getMeasuredWidth());
                qy0Var2.dismiss();
                qy0Var2.c.invalidate();
                break;
            default:
                qy0 qy0Var3 = oy0Var.H;
                qy0Var3.b.setTranslationY(0.0f);
                qy0Var3.b0();
                qy0Var3.j0(qy0Var3.b.getTranslationY());
                oy0Var.invalidate();
                break;
        }
    }
}
