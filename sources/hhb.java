// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class hhb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xgb b;

    public /* synthetic */ hhb(xgb xgbVar, byte b) {
        this.a = b;
        this.b = xgbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xgb xgbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ohb ohbVar = xgbVar.b;
                mj9 mj9Var = ohbVar.u1;
                if (mj9Var != null) {
                    mj9Var.b();
                    ohbVar.w.removeView(ohbVar.u1);
                }
                ohbVar.u1 = null;
                ohbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                mj9 mj9Var2 = xgbVar.b.u1;
                if (mj9Var2 != null) {
                    mj9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
