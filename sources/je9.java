// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class je9 extends AnimatorListenerAdapter {
    public final /* synthetic */ ie9 a;
    public final /* synthetic */ ke9 b;

    public je9(ke9 ke9Var, ie9 ie9Var) {
        this.b = ke9Var;
        this.a = ie9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ie9 ie9Var = this.a;
        ie9Var.setLayerType(0, null);
        this.b.d.removeView(ie9Var);
    }
}
