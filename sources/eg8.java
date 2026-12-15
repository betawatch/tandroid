// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg8 b;

    public /* synthetic */ eg8(hg8 hg8Var, byte b) {
        this.a = b;
        this.b = hg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hg8 hg8Var = this.b;
        switch (b) {
            case 0:
                hg8Var.s1 = null;
                break;
            default:
                hg8Var.t1 = null;
                break;
        }
    }
}
