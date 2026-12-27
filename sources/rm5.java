// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm5 b;

    public /* synthetic */ rm5(wm5 wm5Var, byte b) {
        this.a = b;
        this.b = wm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wm5 wm5Var = this.b;
        switch (b) {
            case 0:
                wm5Var.b.setVisibility(8);
                wm5Var.I = false;
                wm5Var.J = 0.0f;
                break;
            default:
                wm5Var.e.setVisibility(8);
                break;
        }
    }
}
