// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t82 b;

    public /* synthetic */ c82(t82 t82Var, byte b) {
        this.a = b;
        this.b = t82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t82 t82Var = this.b;
        switch (b) {
            case 0:
                t82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                t82Var.Q.setTranslationY(0.0f);
                break;
            default:
                t82Var.r1 = false;
                t82Var.Q.setTranslationY(0.0f);
                t82Var.o0();
                break;
        }
    }
}
