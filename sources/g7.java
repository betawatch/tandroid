// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7 b;

    public /* synthetic */ g7(t7 t7Var, byte b) {
        this.a = b;
        this.b = t7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t7 t7Var = this.b;
        switch (b) {
            case 0:
                t7Var.s.setVisibility(4);
                t7Var.w = null;
                break;
            default:
                t7Var.w = null;
                break;
        }
    }
}
