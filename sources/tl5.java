// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ tl5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.b.setVisibility(8);
                yl5Var.I = false;
                yl5Var.J = 0.0f;
                break;
            default:
                yl5Var.e.setVisibility(8);
                break;
        }
    }
}
