// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j15 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m15 b;

    public /* synthetic */ j15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                break;
        }
    }
}
