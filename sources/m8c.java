// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m8c extends AnimatorListenerAdapter {
    public final /* synthetic */ f9c a;

    public m8c(f9c f9cVar) {
        this.a = f9cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        f9c f9cVar = this.a;
        if (f9cVar.b1 == null) {
            f9cVar.O0[0].setVisibility(4);
        }
    }
}
