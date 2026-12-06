// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lw4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow4 b;

    public /* synthetic */ lw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                break;
        }
    }
}
