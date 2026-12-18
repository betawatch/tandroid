// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b56 b;

    public /* synthetic */ a56(b56 b56Var, byte b) {
        this.a = b;
        this.b = b56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b56 b56Var = this.b;
        switch (b) {
            case 0:
                b56Var.e.W1 = null;
                b56Var.requestLayout();
                break;
            default:
                b56Var.e.W1 = null;
                b56Var.a = false;
                break;
        }
    }
}
