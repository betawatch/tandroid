// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class p3g extends AnimatorListenerAdapter {
    public final /* synthetic */ s12 a;
    public final /* synthetic */ b1g b;
    public final /* synthetic */ q3g c;

    public p3g(q3g q3gVar, s12 s12Var, b1g b1gVar) {
        this.c = q3gVar;
        this.a = s12Var;
        this.b = b1gVar;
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
            pm.x1(this.b);
        }
    }
}
