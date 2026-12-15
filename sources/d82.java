// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v82 b;

    public /* synthetic */ d82(v82 v82Var, byte b) {
        this.a = b;
        this.b = v82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                v82Var.Q.setTranslationY(0.0f);
                break;
            default:
                v82Var.r1 = false;
                v82Var.Q.setTranslationY(0.0f);
                v82Var.p0();
                break;
        }
    }
}
