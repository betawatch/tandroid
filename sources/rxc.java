// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class rxc extends AnimatorListenerAdapter {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ eyc b;
    public final /* synthetic */ sxc c;

    public rxc(sxc sxcVar, w22 w22Var, eyc eycVar) {
        this.c = sxcVar;
        this.a = w22Var;
        this.b = eycVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            ol.u1(this.b);
        }
    }
}
