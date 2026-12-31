// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c99 b;

    public /* synthetic */ t28(c99 c99Var, byte b) {
        this.a = b;
        this.b = c99Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c99 c99Var = this.b;
        switch (b) {
            case 0:
                pm.F2(c99Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                c99Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                c99Var.U = null;
                c99Var.r0 = 0.0f;
                c99Var.p0 = null;
                c99Var.invalidate();
                break;
        }
    }
}
