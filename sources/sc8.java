// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc8 b;

    public /* synthetic */ sc8(uc8 uc8Var, byte b) {
        this.a = b;
        this.b = uc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uc8 uc8Var = this.b;
        switch (b) {
            case 0:
                uc8Var.s = null;
                break;
            default:
                uc8Var.w = null;
                break;
        }
    }
}
