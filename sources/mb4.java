// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ob4 a;

    public mb4(ob4 ob4Var) {
        this.a = ob4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ob4 ob4Var = this.a;
        if (ob4Var.r) {
            ob4Var.d.setVisibility(4);
        } else {
            ob4Var.e.setVisibility(4);
        }
    }
}
