// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class p0g extends AnimatorListenerAdapter {
    public final /* synthetic */ s12 a;
    public final /* synthetic */ b1g b;
    public final /* synthetic */ q0g c;

    public p0g(q0g q0gVar, s12 s12Var, b1g b1gVar) {
        this.c = q0gVar;
        this.a = s12Var;
        this.b = b1gVar;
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
            pm.x1(this.b);
        }
    }
}
