// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ad2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od2 b;

    public /* synthetic */ ad2(od2 od2Var, byte b) {
        this.a = b;
        this.b = od2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od2 od2Var = this.b;
        switch (b) {
            case 0:
                od2Var.W5.O0 = true;
                od2Var.invalidate();
                break;
            default:
                od2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
