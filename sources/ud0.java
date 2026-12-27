// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ud0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge0 b;

    public /* synthetic */ ud0(ge0 ge0Var, byte b) {
        this.a = b;
        this.b = ge0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ge0 ge0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ge0Var.f = false;
                break;
            default:
                ge0Var.x0(false, ge0Var.J ? 1.0f : 0.0f);
                ge0Var.J = false;
                break;
        }
    }
}
