// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class if2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf2 b;

    public /* synthetic */ if2(wf2 wf2Var, byte b) {
        this.a = b;
        this.b = wf2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wf2 wf2Var = this.b;
        switch (b) {
            case 0:
                wf2Var.W5.O0 = true;
                wf2Var.invalidate();
                break;
            default:
                wf2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
