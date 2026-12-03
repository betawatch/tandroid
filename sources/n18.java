// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q99 b;

    public /* synthetic */ n18(q99 q99Var, byte b) {
        this.a = b;
        this.b = q99Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q99 q99Var = this.b;
        switch (b) {
            case 0:
                ol.C2(q99Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                q99Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                q99Var.R = null;
                q99Var.o0 = 0.0f;
                q99Var.m0 = null;
                q99Var.invalidate();
                break;
        }
    }
}
