// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc8 b;

    public /* synthetic */ tc8(vc8 vc8Var, byte b) {
        this.a = b;
        this.b = vc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vc8 vc8Var = this.b;
        switch (b) {
            case 0:
                vc8Var.v1 = null;
                break;
            default:
                vc8Var.w1 = null;
                break;
        }
    }
}
