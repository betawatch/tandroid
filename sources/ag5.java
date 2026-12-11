// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ag5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg5 b;

    public /* synthetic */ ag5(fg5 fg5Var, byte b) {
        this.a = b;
        this.b = fg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fg5 fg5Var = this.b;
        switch (b) {
            case 0:
                fg5Var.b.setVisibility(8);
                fg5Var.F = false;
                fg5Var.G = 0.0f;
                break;
            default:
                fg5Var.e.setVisibility(8);
                break;
        }
    }
}
