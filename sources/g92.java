// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y92 b;

    public /* synthetic */ g92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.T.setTranslationY(0.0f);
                break;
            case 1:
                y92Var.T.setTranslationY(0.0f);
                break;
            default:
                y92Var.u1 = false;
                y92Var.T.setTranslationY(0.0f);
                y92Var.o0();
                break;
        }
    }
}
