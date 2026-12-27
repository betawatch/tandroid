// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class n1f extends AnimatorListenerAdapter {
    public final /* synthetic */ t42 a;
    public final /* synthetic */ vye b;
    public final /* synthetic */ o1f c;

    public n1f(o1f o1fVar, t42 t42Var, vye vyeVar) {
        this.c = o1fVar;
        this.a = t42Var;
        this.b = vyeVar;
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
            an.x1(this.b);
        }
    }
}
