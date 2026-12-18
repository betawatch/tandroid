// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl5 b;
    public final /* synthetic */ rk5 c;

    public /* synthetic */ jj5(rk5 rk5Var, rl5 rl5Var, byte b) {
        this.a = b;
        this.c = rk5Var;
        this.b = rl5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rk5 rk5Var = this.c;
        rl5 rl5Var = this.b;
        switch (b) {
            case 0:
                if (rl5Var.getParent() != null) {
                    rk5Var.b.removeView(rl5Var);
                    break;
                }
                break;
            default:
                if (rl5Var.getParent() != null) {
                    rk5Var.b.removeView(rl5Var);
                    break;
                }
                break;
        }
    }
}
