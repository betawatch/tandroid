// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd8 b;

    public /* synthetic */ hd8(jd8 jd8Var, byte b) {
        this.a = b;
        this.b = jd8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jd8 jd8Var = this.b;
        switch (b) {
            case 0:
                jd8Var.s = null;
                break;
            default:
                jd8Var.w = null;
                break;
        }
    }
}
