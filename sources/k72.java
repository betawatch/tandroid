// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class k72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b82 b;

    public /* synthetic */ k72(b82 b82Var, byte b) {
        this.a = b;
        this.b = b82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                b82Var.Q.setTranslationY(0.0f);
                break;
            default:
                b82Var.r1 = false;
                b82Var.Q.setTranslationY(0.0f);
                b82Var.o0();
                break;
        }
    }
}
