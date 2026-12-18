// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e71 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f71 b;

    public /* synthetic */ e71(f71 f71Var, byte b) {
        this.a = b;
        this.b = f71Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f71 f71Var = this.b;
        switch (b) {
            case 0:
                f71Var.Q = false;
                f71Var.e.t(null, false, true);
                break;
            default:
                f71Var.a0 = 1.0f;
                f71Var.invalidate();
                break;
        }
    }
}
