// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln3 b;

    public /* synthetic */ kn3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ln3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == ln3Var.e) {
                    ln3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = ln3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == ln3Var.e) {
                    ln3Var.e = null;
                    break;
                }
                break;
        }
    }
}
