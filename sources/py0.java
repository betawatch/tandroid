// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class py0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0 b;

    public /* synthetic */ py0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qy0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qy0Var.h = null;
                }
                ws7.e().k(ws7.m1, 512);
                break;
            case 1:
                qy0Var.H = 0.0f;
                sy0 sy0Var = qy0Var.K;
                sy0Var.b.setTranslationX(0.0f);
                sy0Var.c.invalidate();
                break;
            case 2:
                sy0 sy0Var2 = qy0Var.K;
                sy0Var2.P0 = true;
                sy0Var2.b.setTranslationX(qy0Var.getMeasuredWidth());
                sy0Var2.dismiss();
                sy0Var2.c.invalidate();
                break;
            default:
                sy0 sy0Var3 = qy0Var.K;
                sy0Var3.b.setTranslationY(0.0f);
                sy0Var3.b0();
                sy0Var3.j0(sy0Var3.b.getTranslationY());
                qy0Var.invalidate();
                break;
        }
    }
}
