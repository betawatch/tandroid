// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oy9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;

    public /* synthetic */ oy9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.Y = null;
                break;
            case 1:
                uy9Var.V = null;
                break;
            default:
                uy9Var.p0 = null;
                break;
        }
    }
}
