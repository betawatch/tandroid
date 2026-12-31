// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k61 b;

    public /* synthetic */ j61(k61 k61Var, byte b) {
        this.a = b;
        this.b = k61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k61 k61Var = this.b;
        switch (b) {
            case 0:
                k61Var.Q = false;
                k61Var.e.t(null, false, true);
                break;
            default:
                k61Var.a0 = 1.0f;
                k61Var.invalidate();
                break;
        }
    }
}
