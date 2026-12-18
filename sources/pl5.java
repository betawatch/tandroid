// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl5 b;

    public /* synthetic */ pl5(rl5 rl5Var, byte b) {
        this.a = b;
        this.b = rl5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rl5 rl5Var = this.b;
        switch (b) {
            case 0:
                rl5Var.I = false;
                rl5Var.invalidate();
                break;
            case 1:
                ql5 ql5Var = rl5Var.e0;
                float f = rl5Var.c0 ? 0.0f : 1.0f;
                rl5Var.d0 = f;
                ql5Var.setAlpha(f);
                ql5Var.setVisibility(rl5Var.c0 ? 8 : 0);
                rl5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                rl5Var.K0 = null;
                nl5 nl5Var = rl5Var.a;
                nl5Var.setRotationY(0.0f);
                if (!rl5Var.L0) {
                    nl5Var.d.a();
                    break;
                }
                break;
            case 3:
                rl5Var.I = false;
                break;
            default:
                rl5Var.I = false;
                break;
        }
    }
}
