// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm3 b;

    public /* synthetic */ fm3(gm3 gm3Var, byte b) {
        this.a = b;
        this.b = gm3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gm3 gm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = gm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == gm3Var.e) {
                    gm3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = gm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == gm3Var.e) {
                    gm3Var.e = null;
                    break;
                }
                break;
        }
    }
}
