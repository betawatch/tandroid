// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class b3d extends AnimatorListenerAdapter {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ m0d b;
    public final /* synthetic */ c3d c;

    public b3d(c3d c3dVar, b32 b32Var, m0d m0dVar) {
        this.c = c3dVar;
        this.a = b32Var;
        this.b = m0dVar;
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
            am.w1(this.b);
        }
    }
}
