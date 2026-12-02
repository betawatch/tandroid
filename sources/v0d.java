// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class v0d extends AnimatorListenerAdapter {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ fyc b;
    public final /* synthetic */ w0d c;

    public v0d(w0d w0dVar, w22 w22Var, fyc fycVar) {
        this.c = w0dVar;
        this.a = w22Var;
        this.b = fycVar;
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
            ol.u1(this.b);
        }
    }
}
