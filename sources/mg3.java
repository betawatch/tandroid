// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mg3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg3 b;

    public /* synthetic */ mg3(tg3 tg3Var, byte b) {
        this.a = b;
        this.b = tg3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                tg3Var.W3 = 1.0f;
                tg3Var.Z3 = null;
                tg3Var.a4 = null;
                tg3Var.b4 = null;
                tg3Var.invalidate();
                break;
            case 1:
                tg3Var.X3 = 1.0f;
                tg3Var.invalidate();
                break;
            default:
                int i = (tg3Var.T2 ? 1 : 0) + (tg3Var.R2 ? 2 : 0) + (tg3Var.S2 ? 4 : 0);
                int i2 = tg3Var.w4;
                if (i2 != i) {
                    tg3Var.G(i2, i);
                } else {
                    tg3Var.A4 = false;
                    tg3Var.y4 = i2;
                }
                tg3Var.invalidate();
                break;
        }
    }
}
