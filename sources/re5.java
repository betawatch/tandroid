// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class re5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;

    public /* synthetic */ re5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                te5Var.F = false;
                te5Var.invalidate();
                break;
            case 1:
                se5 se5Var = te5Var.b0;
                float f = te5Var.W ? 0.0f : 1.0f;
                te5Var.a0 = f;
                se5Var.setAlpha(f);
                se5Var.setVisibility(te5Var.W ? 8 : 0);
                te5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                te5Var.H0 = null;
                pe5 pe5Var = te5Var.a;
                pe5Var.setRotationY(0.0f);
                if (!te5Var.I0) {
                    pe5Var.d.a();
                    break;
                }
                break;
            case 3:
                te5Var.F = false;
                break;
            default:
                te5Var.F = false;
                break;
        }
    }
}
