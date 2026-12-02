// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
