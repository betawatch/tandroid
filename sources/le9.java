// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class le9 extends AnimatorListenerAdapter {
    public final /* synthetic */ ke9 a;
    public final /* synthetic */ me9 b;

    public le9(me9 me9Var, ke9 ke9Var) {
        this.b = me9Var;
        this.a = ke9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ke9 ke9Var = this.a;
        ke9Var.setLayerType(0, null);
        this.b.d.removeView(ke9Var);
    }
}
