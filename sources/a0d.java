// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class a0d extends AnimatorListenerAdapter {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ m0d b;
    public final /* synthetic */ b0d c;

    public a0d(b0d b0dVar, b32 b32Var, m0d m0dVar) {
        this.c = b0dVar;
        this.a = b32Var;
        this.b = m0dVar;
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
            am.w1(this.b);
        }
    }
}
