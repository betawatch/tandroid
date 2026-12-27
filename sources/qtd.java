// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qtd extends AnimatorListenerAdapter {
    public final /* synthetic */ jud a;

    public qtd(jud judVar) {
        this.a = judVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jud judVar = this.a;
        if (judVar.b1 == null) {
            judVar.O0[0].setVisibility(4);
        }
    }
}
