// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc0 b;

    public /* synthetic */ jc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                wc0Var.f = false;
                break;
            default:
                wc0Var.n0(false, wc0Var.G ? 1.0f : 0.0f);
                wc0Var.G = false;
                break;
        }
    }
}
