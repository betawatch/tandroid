// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm5 b;

    public /* synthetic */ nm5(pm5 pm5Var, byte b) {
        this.a = b;
        this.b = pm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pm5 pm5Var = this.b;
        switch (b) {
            case 0:
                pm5Var.I = false;
                pm5Var.invalidate();
                break;
            case 1:
                om5 om5Var = pm5Var.e0;
                float f = pm5Var.c0 ? 0.0f : 1.0f;
                pm5Var.d0 = f;
                om5Var.setAlpha(f);
                om5Var.setVisibility(pm5Var.c0 ? 8 : 0);
                pm5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                pm5Var.K0 = null;
                lm5 lm5Var = pm5Var.a;
                lm5Var.setRotationY(0.0f);
                if (!pm5Var.L0) {
                    lm5Var.d.a();
                    break;
                }
                break;
            case 3:
                pm5Var.I = false;
                break;
            default:
                pm5Var.I = false;
                break;
        }
    }
}
