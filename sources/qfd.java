// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qfd extends AnimatorListenerAdapter {
    public final /* synthetic */ d42 a;
    public final /* synthetic */ add b;
    public final /* synthetic */ rfd c;

    public qfd(rfd rfdVar, d42 d42Var, add addVar) {
        this.c = rfdVar;
        this.a = d42Var;
        this.b = addVar;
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
            cm.w1(this.b);
        }
    }
}
