// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ie9 extends AnimatorListenerAdapter {
    public final /* synthetic */ he9 a;
    public final /* synthetic */ je9 b;

    public ie9(je9 je9Var, he9 he9Var) {
        this.b = je9Var;
        this.a = he9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        he9 he9Var = this.a;
        he9Var.setLayerType(0, null);
        this.b.d.removeView(he9Var);
    }
}
