// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ec0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc0 b;

    public /* synthetic */ ec0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rc0Var.f = false;
                break;
            default:
                rc0Var.n0(false, rc0Var.G ? 1.0f : 0.0f);
                rc0Var.G = false;
                break;
        }
    }
}
