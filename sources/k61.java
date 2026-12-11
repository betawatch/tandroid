// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;

    public /* synthetic */ k61(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                l61Var.N = false;
                l61Var.e.t(null, false, true);
                break;
            default:
                l61Var.U = 1.0f;
                l61Var.invalidate();
                break;
        }
    }
}
