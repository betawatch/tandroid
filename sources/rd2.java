// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rd2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ rd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.T5.O0 = true;
                yd2Var.invalidate();
                break;
            default:
                yd2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
