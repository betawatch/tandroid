// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class p16 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y16 b;

    public /* synthetic */ p16(y16 y16Var, byte b) {
        this.a = b;
        this.b = y16Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y16 y16Var = this.b;
        switch (b) {
            case 0:
                y16Var.Z1.setTranslationY(0.0f);
                break;
            default:
                y16Var.c2 = false;
                y16Var.Z1.setTranslationY(0.0f);
                y16Var.j0();
                break;
        }
    }
}
