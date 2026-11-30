// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class oy7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az7 b;

    public /* synthetic */ oy7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.L1 = 0.0f;
                az7Var.J1.setAlpha(1.0f);
                az7Var.J1.setVisibility(8);
                az7Var.J1.k();
                break;
            case 1:
                az7Var.d2.setTranslationY(0.0f);
                break;
            default:
                az7Var.g2 = false;
                az7Var.d2.setTranslationY(0.0f);
                az7Var.t0();
                break;
        }
    }
}
