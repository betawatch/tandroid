// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;

    public /* synthetic */ e38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.B1 = 0.0f;
                q38Var.z1.setAlpha(1.0f);
                q38Var.z1.setVisibility(8);
                q38Var.z1.k();
                break;
            case 1:
                q38Var.T1.setTranslationY(0.0f);
                break;
            default:
                q38Var.W1 = false;
                q38Var.T1.setTranslationY(0.0f);
                q38Var.n0();
                break;
        }
    }
}
