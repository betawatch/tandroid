// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb5 b;

    public /* synthetic */ fb5(hb5 hb5Var, byte b) {
        this.a = b;
        this.b = hb5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                hb5Var.F = false;
                hb5Var.invalidate();
                break;
            case 1:
                gb5 gb5Var = hb5Var.b0;
                float f = hb5Var.W ? 0.0f : 1.0f;
                hb5Var.a0 = f;
                gb5Var.setAlpha(f);
                gb5Var.setVisibility(hb5Var.W ? 8 : 0);
                hb5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                hb5Var.H0 = null;
                db5 db5Var = hb5Var.a;
                db5Var.setRotationY(0.0f);
                if (!hb5Var.I0) {
                    db5Var.d.a();
                    break;
                }
                break;
            case 3:
                hb5Var.F = false;
                break;
            default:
                hb5Var.F = false;
                break;
        }
    }
}
