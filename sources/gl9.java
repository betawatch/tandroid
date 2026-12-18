// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gl9 extends AnimatorListenerAdapter {
    public final /* synthetic */ fl9 a;
    public final /* synthetic */ hl9 b;

    public gl9(hl9 hl9Var, fl9 fl9Var) {
        this.b = hl9Var;
        this.a = fl9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        fl9 fl9Var = this.a;
        fl9Var.setLayerType(0, null);
        this.b.d.removeView(fl9Var);
    }
}
