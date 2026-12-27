// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class um9 extends AnimatorListenerAdapter {
    public final /* synthetic */ tm9 a;
    public final /* synthetic */ vm9 b;

    public um9(vm9 vm9Var, tm9 tm9Var) {
        this.b = vm9Var;
        this.a = tm9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        tm9 tm9Var = this.a;
        tm9Var.setLayerType(0, null);
        this.b.d.removeView(tm9Var);
    }
}
