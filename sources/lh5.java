// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh5 b;

    public /* synthetic */ lh5(qh5 qh5Var, byte b) {
        this.a = b;
        this.b = qh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qh5 qh5Var = this.b;
        switch (b) {
            case 0:
                qh5Var.b.setVisibility(8);
                qh5Var.F = false;
                qh5Var.G = 0.0f;
                break;
            default:
                qh5Var.e.setVisibility(8);
                break;
        }
    }
}
