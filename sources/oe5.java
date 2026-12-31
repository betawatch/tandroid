// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oe5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe5 b;

    public /* synthetic */ oe5(qe5 qe5Var, byte b) {
        this.a = b;
        this.b = qe5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                qe5Var.I = false;
                qe5Var.invalidate();
                break;
            case 1:
                pe5 pe5Var = qe5Var.e0;
                float f = qe5Var.c0 ? 0.0f : 1.0f;
                qe5Var.d0 = f;
                pe5Var.setAlpha(f);
                pe5Var.setVisibility(qe5Var.c0 ? 8 : 0);
                qe5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                qe5Var.K0 = null;
                me5 me5Var = qe5Var.a;
                me5Var.setRotationY(0.0f);
                if (!qe5Var.L0) {
                    me5Var.d.a();
                    break;
                }
                break;
            case 3:
                qe5Var.I = false;
                break;
            default:
                qe5Var.I = false;
                break;
        }
    }
}
