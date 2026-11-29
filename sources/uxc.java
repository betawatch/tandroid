// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class uxc extends AnimatorListenerAdapter {
    public final /* synthetic */ o22 a;
    public final /* synthetic */ evc b;
    public final /* synthetic */ vxc c;

    public uxc(vxc vxcVar, o22 o22Var, evc evcVar) {
        this.c = vxcVar;
        this.a = o22Var;
        this.b = evcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.c.b();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.c.b();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            hm.t1(this.b);
        }
    }
}
