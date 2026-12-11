// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dd9 extends AnimatorListenerAdapter {
    public final /* synthetic */ cd9 a;
    public final /* synthetic */ ed9 b;

    public dd9(ed9 ed9Var, cd9 cd9Var) {
        this.b = ed9Var;
        this.a = cd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cd9 cd9Var = this.a;
        cd9Var.setLayerType(0, null);
        this.b.d.removeView(cd9Var);
    }
}
