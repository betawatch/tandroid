// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ju5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku5 b;

    public /* synthetic */ ju5(ku5 ku5Var, byte b) {
        this.a = b;
        this.b = ku5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ku5 ku5Var = this.b;
        switch (b) {
            case 0:
                ku5Var.e.X1 = null;
                ku5Var.requestLayout();
                break;
            default:
                ku5Var.e.X1 = null;
                ku5Var.a = false;
                break;
        }
    }
}
