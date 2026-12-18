// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class my4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny4 b;

    public /* synthetic */ my4(ny4 ny4Var, byte b) {
        this.a = b;
        this.b = ny4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                v18.f(ny4Var.r.a).j(ny4Var.f);
                ny4Var.requestLayout();
                break;
            default:
                ny4Var.d = null;
                ny4Var.a = null;
                ny4Var.b = false;
                break;
        }
    }
}
