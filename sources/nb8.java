// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class nb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    public /* synthetic */ nb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        rb8 rb8Var;
        Runnable runnable;
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                wc8Var.n3 = 0.0f;
                wc8Var.l3.setAlpha(1.0f);
                wc8Var.l3.setVisibility(8);
                wc8Var.l3.k();
                break;
            default:
                super.onAnimationEnd(animator);
                wc8Var.H2.e();
                wc8Var.B2 = wc8Var.i2;
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null && (runnable = pb8Var.x) != null) {
                    runnable.run();
                    pb8Var.x = null;
                }
                if (wc8Var.E1 && !wc8Var.p2) {
                    ujb ujbVar = ((ljb) wc8Var.K1).d;
                    if (ujbVar.y) {
                        ujbVar.y = false;
                        ujbVar.U();
                    }
                }
                if (!wc8Var.p2 && (rb8Var = wc8Var.X2) != null) {
                    rb8Var.setVisibility(8);
                }
                wc8Var.P2 = true;
                wc8Var.invalidate();
                break;
        }
    }
}
