// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class d2d extends AnimatorListenerAdapter {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ q2d b;
    public final /* synthetic */ e2d c;

    public d2d(e2d e2dVar, b32 b32Var, q2d q2dVar) {
        this.c = e2dVar;
        this.a = b32Var;
        this.b = q2dVar;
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
            bm.w1(this.b);
        }
    }
}
