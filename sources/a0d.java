// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class a0d extends AnimatorListenerAdapter {
    public final /* synthetic */ j22 a;
    public final /* synthetic */ jxc b;
    public final /* synthetic */ b0d c;

    public a0d(b0d b0dVar, j22 j22Var, jxc jxcVar) {
        this.c = b0dVar;
        this.a = j22Var;
        this.b = jxcVar;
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
            gl.u1(this.b);
        }
    }
}
