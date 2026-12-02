// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class a18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m18 b;

    public /* synthetic */ a18(m18 m18Var, byte b) {
        this.a = b;
        this.b = m18Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.R1 = 0.0f;
                m18Var.P1.setAlpha(1.0f);
                m18Var.P1.setVisibility(8);
                m18Var.P1.k();
                break;
            case 1:
                m18Var.j2.setTranslationY(0.0f);
                break;
            default:
                m18Var.m2 = false;
                m18Var.j2.setTranslationY(0.0f);
                m18Var.t0();
                break;
        }
    }
}
