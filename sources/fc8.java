// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk9 b;

    public /* synthetic */ fc8(wk9 wk9Var, byte b) {
        this.a = b;
        this.b = wk9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                an.F2(wk9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                wk9Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                wk9Var.U = null;
                wk9Var.r0 = 0.0f;
                wk9Var.p0 = null;
                wk9Var.invalidate();
                break;
        }
    }
}
