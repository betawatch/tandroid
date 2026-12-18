// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rn8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn8 b;

    public /* synthetic */ rn8(tn8 tn8Var, byte b) {
        this.a = b;
        this.b = tn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tn8 tn8Var = this.b;
        switch (b) {
            case 0:
                tn8Var.s = null;
                break;
            default:
                tn8Var.w = null;
                break;
        }
    }
}
