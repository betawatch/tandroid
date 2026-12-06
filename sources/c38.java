// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib9 b;

    public /* synthetic */ c38(ib9 ib9Var, byte b) {
        this.a = b;
        this.b = ib9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ib9 ib9Var = this.b;
        switch (b) {
            case 0:
                ul.D2(ib9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ib9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                ib9Var.R = null;
                ib9Var.o0 = 0.0f;
                ib9Var.m0 = null;
                ib9Var.invalidate();
                break;
        }
    }
}
