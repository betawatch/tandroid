// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg5 b;

    public /* synthetic */ hf5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                jg5Var.K1.setVisibility(4);
                jg5Var.L1.setVisibility(4);
                jg5Var.J1.setVisibility(4);
                break;
            default:
                jg5Var.W1 = null;
                break;
        }
    }
}
