// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r08 b;

    public /* synthetic */ q08(r08 r08Var, byte b) {
        this.a = b;
        this.b = r08Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.K = null;
                r08Var.f.f(new qg7(this, (byte) 19));
                break;
            default:
                r08Var.f.f(new qg7(this, (byte) 20));
                break;
        }
    }
}
