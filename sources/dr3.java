// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dr3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er3 b;

    public /* synthetic */ dr3(er3 er3Var, byte b) {
        this.a = b;
        this.b = er3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        er3 er3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = er3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == er3Var.e) {
                    er3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = er3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == er3Var.e) {
                    er3Var.e = null;
                    break;
                }
                break;
        }
    }
}
