// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qf4 extends AnimatorListenerAdapter {
    public final /* synthetic */ sf4 a;

    public qf4(sf4 sf4Var) {
        this.a = sf4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        sf4 sf4Var = this.a;
        if (sf4Var.r) {
            sf4Var.d.setVisibility(4);
        } else {
            sf4Var.e.setVisibility(4);
        }
    }
}
