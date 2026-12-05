// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jzc extends AnimatorListenerAdapter {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ vzc b;
    public final /* synthetic */ kzc c;

    public jzc(kzc kzcVar, w22 w22Var, vzc vzcVar) {
        this.c = kzcVar;
        this.a = w22Var;
        this.b = vzcVar;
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
            pl.v1(this.b);
        }
    }
}
