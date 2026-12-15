// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class e5d extends AnimatorListenerAdapter {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ o2d b;
    public final /* synthetic */ f5d c;

    public e5d(f5d f5dVar, b32 b32Var, o2d o2dVar) {
        this.c = f5dVar;
        this.a = b32Var;
        this.b = o2dVar;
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
            bm.w1(this.b);
        }
    }
}
