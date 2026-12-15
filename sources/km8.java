// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class km8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm8 b;

    public /* synthetic */ km8(lm8 lm8Var, byte b) {
        this.a = b;
        this.b = lm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lm8 lm8Var = this.b;
        switch (b) {
            case 0:
                lm8Var.a.n.setVisibility(8);
                break;
            default:
                lm8Var.a.h.setVisibility(8);
                break;
        }
    }
}
