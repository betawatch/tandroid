// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m3g extends AnimatorListenerAdapter {
    public final /* synthetic */ f12 a;
    public final /* synthetic */ x0g b;
    public final /* synthetic */ n3g c;

    public m3g(n3g n3gVar, f12 f12Var, x0g x0gVar) {
        this.c = n3gVar;
        this.a = f12Var;
        this.b = x0gVar;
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
