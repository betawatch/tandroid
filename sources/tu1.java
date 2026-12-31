// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tu1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk7 b;

    public /* synthetic */ tu1(vk7 vk7Var, byte b) {
        this.a = b;
        this.b = vk7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vk7 vk7Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                vk7Var.u(1.0f);
                break;
            default:
                super.onAnimationEnd(animator);
                vk7Var.u(1.0f);
                break;
        }
    }
}
