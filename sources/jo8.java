// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jo8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo8 b;

    public /* synthetic */ jo8(qo8 qo8Var, byte b) {
        this.a = b;
        this.b = qo8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qo8 qo8Var = this.b;
        switch (b) {
            case 0:
                qo8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                qo8Var.S.setTranslationY(0.0f);
                break;
            default:
                qo8Var.S.setTranslationY(0.0f);
                qo8Var.n0();
                break;
        }
    }
}
